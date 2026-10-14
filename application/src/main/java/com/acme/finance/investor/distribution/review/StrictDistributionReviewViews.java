package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictDistributionReviewViews {
    private StrictDistributionReviewViews() {}

    public static StrictDistributionReviewView toStrictDistributionReviewView(StrictDistributionReview item) {
        return new StrictDistributionReviewView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getChecksum(), 40),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictDistributionReviewView> toStrictDistributionReviewViews(List<StrictDistributionReview> items) {
        List<StrictDistributionReviewView> views = new ArrayList<>();
        for (StrictDistributionReview item : items) {
            views.add(toStrictDistributionReviewView(item));
        }
        return views;
    }

    public static double sumStrictDistributionReviewView(StrictDistributionReviewView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedVersion + (double) parsedValueDate;
    }
}
