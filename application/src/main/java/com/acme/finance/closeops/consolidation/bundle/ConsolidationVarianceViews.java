package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationVarianceViews {
    private ConsolidationVarianceViews() {}

    public static ConsolidationVarianceView toConsolidationVarianceView(ConsolidationVariance item) {
        return new ConsolidationVarianceView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationVarianceView> toConsolidationVarianceViews(List<ConsolidationVariance> items) {
        List<ConsolidationVarianceView> views = new ArrayList<>();
        for (ConsolidationVariance item : items) {
            views.add(toConsolidationVarianceView(item));
        }
        return views;
    }

    public static double sumConsolidationVarianceView(ConsolidationVarianceView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedUpdatedAt + parsedRate + (double) parsedStartsAt;
    }
}
