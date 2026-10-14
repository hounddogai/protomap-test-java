package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingCheckpointViews {
    private RatingCheckpointViews() {}

    public static RatingCheckpointView toRatingCheckpointView(RatingCheckpoint item) {
        return new RatingCheckpointView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingCheckpointView> toRatingCheckpointViews(List<RatingCheckpoint> items) {
        List<RatingCheckpointView> views = new ArrayList<>();
        for (RatingCheckpoint item : items) {
            views.add(toRatingCheckpointView(item));
        }
        return views;
    }

    public static double sumRatingCheckpointView(RatingCheckpointView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedWeight = Double.parseDouble(view.weightText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedBatchSize + parsedWeight + parsedFloorValue;
    }
}
