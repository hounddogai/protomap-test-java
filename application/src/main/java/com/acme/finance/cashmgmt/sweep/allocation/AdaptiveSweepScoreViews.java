package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveSweepScoreViews {
    private AdaptiveSweepScoreViews() {}

    public static AdaptiveSweepScoreView toAdaptiveSweepScoreView(AdaptiveSweepScore item) {
        return new AdaptiveSweepScoreView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getTenorDays()),
                item.getGlAccount(),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveSweepScoreView> toAdaptiveSweepScoreViews(List<AdaptiveSweepScore> items) {
        List<AdaptiveSweepScoreView> views = new ArrayList<>();
        for (AdaptiveSweepScore item : items) {
            views.add(toAdaptiveSweepScoreView(item));
        }
        return views;
    }

    public static double sumAdaptiveSweepScoreView(AdaptiveSweepScoreView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedTenorDays;
    }
}
