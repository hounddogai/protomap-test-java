package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimarySweepRuleViews {
    private PrimarySweepRuleViews() {}

    public static PrimarySweepRuleView toPrimarySweepRuleView(PrimarySweepRule item) {
        return new PrimarySweepRuleView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getDescription(), 40),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimarySweepRuleView> toPrimarySweepRuleViews(List<PrimarySweepRule> items) {
        List<PrimarySweepRuleView> views = new ArrayList<>();
        for (PrimarySweepRule item : items) {
            views.add(toPrimarySweepRuleView(item));
        }
        return views;
    }

    public static double sumPrimarySweepRuleView(PrimarySweepRuleView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedExposure + parsedFloorValue + parsedApprovalLimit;
    }
}
