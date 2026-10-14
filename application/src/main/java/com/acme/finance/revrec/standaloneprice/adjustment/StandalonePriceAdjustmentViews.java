package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceAdjustmentViews {
    private StandalonePriceAdjustmentViews() {}

    public static StandalonePriceAdjustmentView toStandalonePriceAdjustmentView(StandalonePriceAdjustment item) {
        return new StandalonePriceAdjustmentView(
                item.getCode(),
                item.getLabel(),
                item.getFiscalPeriod(),
                Integer.toString(item.getBatchSize()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceAdjustmentView> toStandalonePriceAdjustmentViews(List<StandalonePriceAdjustment> items) {
        List<StandalonePriceAdjustmentView> views = new ArrayList<>();
        for (StandalonePriceAdjustment item : items) {
            views.add(toStandalonePriceAdjustmentView(item));
        }
        return views;
    }

    public static double sumStandalonePriceAdjustmentView(StandalonePriceAdjustmentView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedBatchSize;
    }
}
