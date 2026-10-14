package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualPolicyBreachAdjustmentViews {
    private ManualPolicyBreachAdjustmentViews() {}

    public static ManualPolicyBreachAdjustmentView toManualPolicyBreachAdjustmentView(ManualPolicyBreachAdjustment item) {
        return new ManualPolicyBreachAdjustmentView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getSegment(),
                item.getTimezone(),
                Text.truncate(item.getEntityCode(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualPolicyBreachAdjustmentView> toManualPolicyBreachAdjustmentViews(List<ManualPolicyBreachAdjustment> items) {
        List<ManualPolicyBreachAdjustmentView> views = new ArrayList<>();
        for (ManualPolicyBreachAdjustment item : items) {
            views.add(toManualPolicyBreachAdjustmentView(item));
        }
        return views;
    }

    public static double sumManualPolicyBreachAdjustmentView(ManualPolicyBreachAdjustmentView view) {
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return parsedFxRate;
    }
}
