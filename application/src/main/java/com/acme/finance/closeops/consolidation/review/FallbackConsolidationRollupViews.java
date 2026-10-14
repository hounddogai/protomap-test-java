package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackConsolidationRollupViews {
    private FallbackConsolidationRollupViews() {}

    public static FallbackConsolidationRollupView toFallbackConsolidationRollupView(FallbackConsolidationRollup item) {
        return new FallbackConsolidationRollupView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getRegion(), 64),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Text.truncate(item.getCounterparty(), 80),
                Integer.toString(item.getPriority()),
                item.getSource(),
                Integer.toString(item.getUpdatedAt()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackConsolidationRollupView> toFallbackConsolidationRollupViews(List<FallbackConsolidationRollup> items) {
        List<FallbackConsolidationRollupView> views = new ArrayList<>();
        for (FallbackConsolidationRollup item : items) {
            views.add(toFallbackConsolidationRollupView(item));
        }
        return views;
    }

    public static double sumFallbackConsolidationRollupView(FallbackConsolidationRollupView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedPrincipal + parsedMaximum + (double) parsedPriority;
    }
}
