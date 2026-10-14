package com.acme.finance.credit.rating.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingSlotViews {
    private RatingSlotViews() {}

    public static RatingSlotView toRatingSlotView(RatingSlot item) {
        return new RatingSlotView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingSlotView> toRatingSlotViews(List<RatingSlot> items) {
        List<RatingSlotView> views = new ArrayList<>();
        for (RatingSlot item : items) {
            views.add(toRatingSlotView(item));
        }
        return views;
    }

    public static double sumRatingSlotView(RatingSlotView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedScore = Double.parseDouble(view.score());
        return parsedThreshold + (double) parsedRevision + parsedScore;
    }
}
