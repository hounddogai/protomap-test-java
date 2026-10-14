package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionEstimateViews {
    private PlanVersionEstimateViews() {}

    public static PlanVersionEstimateView toPlanVersionEstimateView(PlanVersionEstimate item) {
        return new PlanVersionEstimateView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getTimezone(), 120),
                item.getPhone(),
                item.getChannel(),
                Text.truncate(item.getCostCenter(), 64),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionEstimateView> toPlanVersionEstimateViews(List<PlanVersionEstimate> items) {
        List<PlanVersionEstimateView> views = new ArrayList<>();
        for (PlanVersionEstimate item : items) {
            views.add(toPlanVersionEstimateView(item));
        }
        return views;
    }

    public static double sumPlanVersionEstimateView(PlanVersionEstimateView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedAttempts + (double) parsedValueDate;
    }
}
