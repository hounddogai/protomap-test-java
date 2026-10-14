package com.acme.finance.investor.nav.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavReviewViews {
    private NavReviewViews() {}

    public static NavReviewView toNavReviewView(NavReview item) {
        return new NavReviewView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getAttempts()),
                item.getCounterparty(),
                Text.truncate(item.getContactEmail(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavReviewView> toNavReviewViews(List<NavReview> items) {
        List<NavReviewView> views = new ArrayList<>();
        for (NavReview item : items) {
            views.add(toNavReviewView(item));
        }
        return views;
    }

    public static double sumNavReviewView(NavReviewView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return parsedFloorValue + (double) parsedAttempts + parsedFxRate;
    }
}
