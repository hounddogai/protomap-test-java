package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionOverrideViews {
    private PlanVersionOverrideViews() {}

    public static PlanVersionOverrideView toPlanVersionOverrideView(PlanVersionOverride item) {
        return new PlanVersionOverrideView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getRegion(),
                Text.truncate(item.getCounterparty(), 80),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getExternalRef(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionOverrideView> toPlanVersionOverrideViews(List<PlanVersionOverride> items) {
        List<PlanVersionOverrideView> views = new ArrayList<>();
        for (PlanVersionOverride item : items) {
            views.add(toPlanVersionOverrideView(item));
        }
        return views;
    }

    public static double sumPlanVersionOverrideView(PlanVersionOverrideView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return parsedInterestRate;
    }
}
