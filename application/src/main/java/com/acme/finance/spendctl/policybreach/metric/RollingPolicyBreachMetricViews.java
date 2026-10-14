package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingPolicyBreachMetricViews {
    private RollingPolicyBreachMetricViews() {}

    public static RollingPolicyBreachMetricView toRollingPolicyBreachMetricView(RollingPolicyBreachMetric item) {
        return new RollingPolicyBreachMetricView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 120),
                item.getGlAccount(),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingPolicyBreachMetricView> toRollingPolicyBreachMetricViews(List<RollingPolicyBreachMetric> items) {
        List<RollingPolicyBreachMetricView> views = new ArrayList<>();
        for (RollingPolicyBreachMetric item : items) {
            views.add(toRollingPolicyBreachMetricView(item));
        }
        return views;
    }

    public static double sumRollingPolicyBreachMetricView(RollingPolicyBreachMetricView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedTenorDays + parsedApprovalLimit;
    }
}
