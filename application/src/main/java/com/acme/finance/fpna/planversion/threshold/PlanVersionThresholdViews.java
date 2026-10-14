package com.acme.finance.fpna.planversion.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionThresholdViews {
    private PlanVersionThresholdViews() {}

    public static PlanVersionThresholdView toPlanVersionThresholdView(PlanVersionThreshold item) {
        return new PlanVersionThresholdView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getCounterparty(),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getLocale(), 120),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionThresholdView> toPlanVersionThresholdViews(List<PlanVersionThreshold> items) {
        List<PlanVersionThresholdView> views = new ArrayList<>();
        for (PlanVersionThreshold item : items) {
            views.add(toPlanVersionThresholdView(item));
        }
        return views;
    }

    public static double sumPlanVersionThresholdView(PlanVersionThresholdView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedScore = Double.parseDouble(view.score());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedBatchSize + parsedScore + parsedRate;
    }
}
