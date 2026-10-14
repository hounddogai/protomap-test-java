package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceCheckpointViews {
    private StandalonePriceCheckpointViews() {}

    public static StandalonePriceCheckpointView toStandalonePriceCheckpointView(StandalonePriceCheckpoint item) {
        return new StandalonePriceCheckpointView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getAttempts()),
                item.getContactEmail(),
                Integer.toString(item.getStartsAt()),
                item.getEntityCode(),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceCheckpointView> toStandalonePriceCheckpointViews(List<StandalonePriceCheckpoint> items) {
        List<StandalonePriceCheckpointView> views = new ArrayList<>();
        for (StandalonePriceCheckpoint item : items) {
            views.add(toStandalonePriceCheckpointView(item));
        }
        return views;
    }

    public static double sumStandalonePriceCheckpointView(StandalonePriceCheckpointView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedAttempts + (double) parsedStartsAt + (double) parsedRevision;
    }
}
