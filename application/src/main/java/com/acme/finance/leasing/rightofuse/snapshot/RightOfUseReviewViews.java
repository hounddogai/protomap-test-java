package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseReviewViews {
    private RightOfUseReviewViews() {}

    public static RightOfUseReviewView toRightOfUseReviewView(RightOfUseReview item) {
        return new RightOfUseReviewView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 40),
                item.getSummary(),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getChannel(), 64),
                Integer.toString(item.getAttempts()),
                item.getName(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getEndsAt()),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseReviewView> toRightOfUseReviewViews(List<RightOfUseReview> items) {
        List<RightOfUseReviewView> views = new ArrayList<>();
        for (RightOfUseReview item : items) {
            views.add(toRightOfUseReviewView(item));
        }
        return views;
    }

    public static double sumRightOfUseReviewView(RightOfUseReviewView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedCapacity + (double) parsedAttempts + (double) parsedEndsAt;
    }
}
