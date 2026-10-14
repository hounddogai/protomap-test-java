package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanMetricViews {
    private HeadcountPlanMetricViews() {}

    public static HeadcountPlanMetricView toHeadcountPlanMetricView(HeadcountPlanMetric item) {
        return new HeadcountPlanMetricView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.isApproved()),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getFiscalPeriod(), 64),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanMetricView> toHeadcountPlanMetricViews(List<HeadcountPlanMetric> items) {
        List<HeadcountPlanMetricView> views = new ArrayList<>();
        for (HeadcountPlanMetric item : items) {
            views.add(toHeadcountPlanMetricView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanMetricView(HeadcountPlanMetricView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedAttempts + parsedPrincipal + parsedApprovalLimit;
    }
}
