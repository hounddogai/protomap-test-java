package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingTemplateViews {
    private RatingTemplateViews() {}

    public static RatingTemplateView toRatingTemplateView(RatingTemplate item) {
        return new RatingTemplateView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getFiscalPeriod(), 64),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingTemplateView> toRatingTemplateViews(List<RatingTemplate> items) {
        List<RatingTemplateView> views = new ArrayList<>();
        for (RatingTemplate item : items) {
            views.add(toRatingTemplateView(item));
        }
        return views;
    }

    public static double sumRatingTemplateView(RatingTemplateView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedThreshold + (double) parsedRetries;
    }
}
