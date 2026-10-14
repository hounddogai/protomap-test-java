package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionReviewViews {
    private DistributionReviewViews() {}

    public static DistributionReviewView toDistributionReviewView(DistributionReview item) {
        return new DistributionReviewView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getSource(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionReviewView> toDistributionReviewViews(List<DistributionReview> items) {
        List<DistributionReviewView> views = new ArrayList<>();
        for (DistributionReview item : items) {
            views.add(toDistributionReviewView(item));
        }
        return views;
    }

    public static double sumDistributionReviewView(DistributionReviewView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedTenorDays + (double) parsedRevision;
    }
}
