package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredSweepReviewViews {
    private TieredSweepReviewViews() {}

    public static TieredSweepReviewView toTieredSweepReviewView(TieredSweepReview item) {
        return new TieredSweepReviewView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isActive()),
                Text.truncate(item.getCurrency(), 64),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getChannel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getReviewer(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredSweepReviewView> toTieredSweepReviewViews(List<TieredSweepReview> items) {
        List<TieredSweepReviewView> views = new ArrayList<>();
        for (TieredSweepReview item : items) {
            views.add(toTieredSweepReviewView(item));
        }
        return views;
    }

    public static double sumTieredSweepReviewView(TieredSweepReviewView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedCost + parsedPrincipal + (double) parsedVersion;
    }
}
