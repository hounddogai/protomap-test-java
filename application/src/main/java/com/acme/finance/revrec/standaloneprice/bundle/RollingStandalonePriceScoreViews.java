package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingStandalonePriceScoreViews {
    private RollingStandalonePriceScoreViews() {}

    public static RollingStandalonePriceScoreView toRollingStandalonePriceScoreView(RollingStandalonePriceScore item) {
        return new RollingStandalonePriceScoreView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getSequence()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingStandalonePriceScoreView> toRollingStandalonePriceScoreViews(List<RollingStandalonePriceScore> items) {
        List<RollingStandalonePriceScoreView> views = new ArrayList<>();
        for (RollingStandalonePriceScore item : items) {
            views.add(toRollingStandalonePriceScoreView(item));
        }
        return views;
    }

    public static double sumRollingStandalonePriceScoreView(RollingStandalonePriceScoreView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedRate = Double.parseDouble(view.rate());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedBatchSize + parsedRate + parsedFloorValue;
    }
}
