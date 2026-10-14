package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveNavReviewViews {
    private AdaptiveNavReviewViews() {}

    public static AdaptiveNavReviewView toAdaptiveNavReviewView(AdaptiveNavReview item) {
        return new AdaptiveNavReviewView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getContactEmail(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveNavReviewView> toAdaptiveNavReviewViews(List<AdaptiveNavReview> items) {
        List<AdaptiveNavReviewView> views = new ArrayList<>();
        for (AdaptiveNavReview item : items) {
            views.add(toAdaptiveNavReviewView(item));
        }
        return views;
    }

    public static double sumAdaptiveNavReviewView(AdaptiveNavReviewView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedSequence + (double) parsedWindowDays;
    }
}
