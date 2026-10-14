package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingVarianceCycleViews {
    private PendingVarianceCycleViews() {}

    public static PendingVarianceCycleView toPendingVarianceCycleView(PendingVarianceCycle item) {
        return new PendingVarianceCycleView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getPhone(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingVarianceCycleView> toPendingVarianceCycleViews(List<PendingVarianceCycle> items) {
        List<PendingVarianceCycleView> views = new ArrayList<>();
        for (PendingVarianceCycle item : items) {
            views.add(toPendingVarianceCycleView(item));
        }
        return views;
    }

    public static double sumPendingVarianceCycleView(PendingVarianceCycleView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedMinimum + parsedTaxRate + (double) parsedEndsAt;
    }
}
