package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientPlanVersionAdjustmentViews {
    private LenientPlanVersionAdjustmentViews() {}

    public static LenientPlanVersionAdjustmentView toLenientPlanVersionAdjustmentView(LenientPlanVersionAdjustment item) {
        return new LenientPlanVersionAdjustmentView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                item.getTitle(),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getInvoiceRef(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientPlanVersionAdjustmentView> toLenientPlanVersionAdjustmentViews(List<LenientPlanVersionAdjustment> items) {
        List<LenientPlanVersionAdjustmentView> views = new ArrayList<>();
        for (LenientPlanVersionAdjustment item : items) {
            views.add(toLenientPlanVersionAdjustmentView(item));
        }
        return views;
    }

    public static double sumLenientPlanVersionAdjustmentView(LenientPlanVersionAdjustmentView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return parsedDiscount + parsedThreshold + (double) parsedQuantity;
    }
}
