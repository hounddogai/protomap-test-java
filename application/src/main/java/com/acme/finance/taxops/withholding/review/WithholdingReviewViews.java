package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingReviewViews {
    private WithholdingReviewViews() {}

    public static WithholdingReviewView toWithholdingReviewView(WithholdingReview item) {
        return new WithholdingReviewView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getOwnerId(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getCreatedAt()),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingReviewView> toWithholdingReviewViews(List<WithholdingReview> items) {
        List<WithholdingReviewView> views = new ArrayList<>();
        for (WithholdingReview item : items) {
            views.add(toWithholdingReviewView(item));
        }
        return views;
    }

    public static double sumWithholdingReviewView(WithholdingReviewView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedWindowDays + (double) parsedCreatedAt;
    }
}
