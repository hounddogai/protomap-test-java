package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalVarianceReviewViews {
    private RegionalVarianceReviewViews() {}

    public static RegionalVarianceReviewView toRegionalVarianceReviewView(RegionalVarianceReview item) {
        return new RegionalVarianceReviewView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getSegment(), 40),
                Integer.toString(item.getWindowDays()),
                item.getTimezone(),
                String.valueOf(item.isArchived()),
                item.getCurrency(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalVarianceReviewView> toRegionalVarianceReviewViews(List<RegionalVarianceReview> items) {
        List<RegionalVarianceReviewView> views = new ArrayList<>();
        for (RegionalVarianceReview item : items) {
            views.add(toRegionalVarianceReviewView(item));
        }
        return views;
    }

    public static double sumRegionalVarianceReviewView(RegionalVarianceReviewView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedWindowDays + (double) parsedStartsAt;
    }
}
