package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackExposureBudgetViews {
    private FallbackExposureBudgetViews() {}

    public static FallbackExposureBudgetView toFallbackExposureBudgetView(FallbackExposureBudget item) {
        return new FallbackExposureBudgetView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 120),
                item.getLabel(),
                Text.truncate(item.getDescription(), 40),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.isVisible()),
                item.getSegment(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackExposureBudgetView> toFallbackExposureBudgetViews(List<FallbackExposureBudget> items) {
        List<FallbackExposureBudgetView> views = new ArrayList<>();
        for (FallbackExposureBudget item : items) {
            views.add(toFallbackExposureBudgetView(item));
        }
        return views;
    }

    public static double sumFallbackExposureBudgetView(FallbackExposureBudgetView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedStartsAt + (double) parsedEndsAt + (double) parsedBatchSize;
    }
}
