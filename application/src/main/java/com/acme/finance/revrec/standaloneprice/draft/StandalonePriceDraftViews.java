package com.acme.finance.revrec.standaloneprice.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceDraftViews {
    private StandalonePriceDraftViews() {}

    public static StandalonePriceDraftView toStandalonePriceDraftView(StandalonePriceDraft item) {
        return new StandalonePriceDraftView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getLedgerCode(),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getCountry(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceDraftView> toStandalonePriceDraftViews(List<StandalonePriceDraft> items) {
        List<StandalonePriceDraftView> views = new ArrayList<>();
        for (StandalonePriceDraft item : items) {
            views.add(toStandalonePriceDraftView(item));
        }
        return views;
    }

    public static double sumStandalonePriceDraftView(StandalonePriceDraftView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedBatchSize;
    }
}
