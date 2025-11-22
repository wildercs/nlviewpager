package com.wildercs.nlviewpager;

import android.support.v4.view.PagerAdapter;
import android.view.View;

import java.util.List;

/**
 * Created by tiago on 11/15/17.
 */

public class NLViewPagerAdapter extends PagerAdapter {

    private final List<?> list;
    private boolean enableCarrouselMode;

    public NLViewPagerAdapter(List<?> list) {
        this.list = list;
        enableCarrouselMode = false;
    }

    @Override
    public int getCount() {
        if(enableCarrouselMode) {
            return list.size() * 500;
        }else{
            return list.size();
        }
    }

    @Override
    public boolean isViewFromObject(View view, Object object) {
        return false;
    }

    public void enableCarrousel(){
        enableCarrouselMode = true;
        notifyDataSetChanged();
    }

    public void disableCarrousel(){
        enableCarrouselMode = false;
        notifyDataSetChanged();
    }

    public int getMiddlePosition(){
        if (list.isEmpty()) {
            return 0;
        } else {
            return (list.size() * 500) / 2;
        }
    }

    public void removeItem(int position) {
        int itemPosition;

        if(enableCarrouselMode) {
            itemPosition = position % list.size();
        }else{
            itemPosition = position;
        }

        list.remove(list.get(itemPosition));
        notifyDataSetChanged();
    }
}
