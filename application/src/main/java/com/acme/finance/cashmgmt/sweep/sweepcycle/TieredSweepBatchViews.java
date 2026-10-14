package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredSweepBatchViews {
    private TieredSweepBatchViews() {}

    public static TieredSweepBatchView toTieredSweepBatchView(TieredSweepBatch item) {
        return new TieredSweepBatchView(
                item.getCode(),
                item.getName(),
                item.getSegment(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getCategory(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredSweepBatchView> toTieredSweepBatchViews(List<TieredSweepBatch> items) {
        List<TieredSweepBatchView> views = new ArrayList<>();
        for (TieredSweepBatch item : items) {
            views.add(toTieredSweepBatchView(item));
        }
        return views;
    }

    public static double sumTieredSweepBatchView(TieredSweepBatchView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedAmount;
    }
}
