package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionMappingViews {
    private PlanVersionMappingViews() {}

    public static PlanVersionMappingView toPlanVersionMappingView(PlanVersionMapping item) {
        return new PlanVersionMappingView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getChannel(), 80),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionMappingView> toPlanVersionMappingViews(List<PlanVersionMapping> items) {
        List<PlanVersionMappingView> views = new ArrayList<>();
        for (PlanVersionMapping item : items) {
            views.add(toPlanVersionMappingView(item));
        }
        return views;
    }

    public static double sumPlanVersionMappingView(PlanVersionMappingView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedValueDate + parsedMinimum + parsedInterestRate;
    }
}
