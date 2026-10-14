package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingBundleViews {
    private RatingBundleViews() {}

    public static RatingBundleView toRatingBundleView(RatingBundle item) {
        return new RatingBundleView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getFiscalPeriod(), 80),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingBundleView> toRatingBundleViews(List<RatingBundle> items) {
        List<RatingBundleView> views = new ArrayList<>();
        for (RatingBundle item : items) {
            views.add(toRatingBundleView(item));
        }
        return views;
    }

    public static double sumRatingBundleView(RatingBundleView view) {
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedLimit + (double) parsedRetries + parsedThreshold;
    }
}
