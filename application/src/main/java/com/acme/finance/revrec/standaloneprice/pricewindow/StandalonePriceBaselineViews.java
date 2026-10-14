package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceBaselineViews {
    private StandalonePriceBaselineViews() {}

    public static StandalonePriceBaselineView toStandalonePriceBaselineView(StandalonePriceBaseline item) {
        return new StandalonePriceBaselineView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Text.truncate(item.getContactEmail(), 120),
                item.getLabel(),
                item.getCurrency(),
                item.getExternalRef(),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getSummary(), 40),
                Integer.toString(item.getPriority()),
                item.getLedgerCode(),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceBaselineView> toStandalonePriceBaselineViews(List<StandalonePriceBaseline> items) {
        List<StandalonePriceBaselineView> views = new ArrayList<>();
        for (StandalonePriceBaseline item : items) {
            views.add(toStandalonePriceBaselineView(item));
        }
        return views;
    }

    public static double sumStandalonePriceBaselineView(StandalonePriceBaselineView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedPriority = Integer.parseInt(view.priorityText());
        return (double) parsedBatchSize + (double) parsedPriority;
    }
}
