package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionPreferenceViews {
    private PlanVersionPreferenceViews() {}

    public static PlanVersionPreferenceView toPlanVersionPreferenceView(PlanVersionPreference item) {
        return new PlanVersionPreferenceView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                item.getReviewer(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionPreferenceView> toPlanVersionPreferenceViews(List<PlanVersionPreference> items) {
        List<PlanVersionPreferenceView> views = new ArrayList<>();
        for (PlanVersionPreference item : items) {
            views.add(toPlanVersionPreferenceView(item));
        }
        return views;
    }

    public static double sumPlanVersionPreferenceView(PlanVersionPreferenceView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedBatchSize + (double) parsedSequence + parsedFxRate;
    }
}
