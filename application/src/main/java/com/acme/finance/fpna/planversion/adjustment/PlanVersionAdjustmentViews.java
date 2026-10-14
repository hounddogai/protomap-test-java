package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionAdjustmentViews {
    private PlanVersionAdjustmentViews() {}

    public static PlanVersionAdjustmentView toPlanVersionAdjustmentView(PlanVersionAdjustment item) {
        return new PlanVersionAdjustmentView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getQuantity()),
                item.getInvoiceRef(),
                Integer.toString(item.getRevision()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getRegion(),
                String.valueOf(item.isArchived()),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionAdjustmentView> toPlanVersionAdjustmentViews(List<PlanVersionAdjustment> items) {
        List<PlanVersionAdjustmentView> views = new ArrayList<>();
        for (PlanVersionAdjustment item : items) {
            views.add(toPlanVersionAdjustmentView(item));
        }
        return views;
    }

    public static double sumPlanVersionAdjustmentView(PlanVersionAdjustmentView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedRevision = Integer.parseInt(view.revisionText());
        return parsedAmount + (double) parsedQuantity + (double) parsedRevision;
    }
}
