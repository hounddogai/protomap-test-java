package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackEliminationBatchViews {
    private FallbackEliminationBatchViews() {}

    public static FallbackEliminationBatchView toFallbackEliminationBatchView(FallbackEliminationBatch item) {
        return new FallbackEliminationBatchView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getCurrency(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackEliminationBatchView> toFallbackEliminationBatchViews(List<FallbackEliminationBatch> items) {
        List<FallbackEliminationBatchView> views = new ArrayList<>();
        for (FallbackEliminationBatch item : items) {
            views.add(toFallbackEliminationBatchView(item));
        }
        return views;
    }

    public static double sumFallbackEliminationBatchView(FallbackEliminationBatchView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedPrincipal + (double) parsedEndsAt + (double) parsedStartsAt;
    }
}
