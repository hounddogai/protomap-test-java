package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingManifestViews {
    private RatingManifestViews() {}

    public static RatingManifestView toRatingManifestView(RatingManifest item) {
        return new RatingManifestView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getAttempts()),
                item.getDescription(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getValueDate()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getBatchSize()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingManifestView> toRatingManifestViews(List<RatingManifest> items) {
        List<RatingManifestView> views = new ArrayList<>();
        for (RatingManifest item : items) {
            views.add(toRatingManifestView(item));
        }
        return views;
    }

    public static double sumRatingManifestView(RatingManifestView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedAttempts + (double) parsedValueDate + parsedMinimum;
    }
}
