package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalPurchaseCardCheckpointViews {
    private SeasonalPurchaseCardCheckpointViews() {}

    public static SeasonalPurchaseCardCheckpointView toSeasonalPurchaseCardCheckpointView(SeasonalPurchaseCardCheckpoint item) {
        return new SeasonalPurchaseCardCheckpointView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                item.getContactEmail(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getEndsAt()),
                item.getExternalRef(),
                item.getChannel(),
                Integer.toString(item.getBatchSize()),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalPurchaseCardCheckpointView> toSeasonalPurchaseCardCheckpointViews(List<SeasonalPurchaseCardCheckpoint> items) {
        List<SeasonalPurchaseCardCheckpointView> views = new ArrayList<>();
        for (SeasonalPurchaseCardCheckpoint item : items) {
            views.add(toSeasonalPurchaseCardCheckpointView(item));
        }
        return views;
    }

    public static double sumSeasonalPurchaseCardCheckpointView(SeasonalPurchaseCardCheckpointView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedQuantity + (double) parsedEndsAt + (double) parsedBatchSize;
    }
}
