package com.acme.finance.spendctl.policybreach.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachBatchViews {
    private PolicyBreachBatchViews() {}

    public static PolicyBreachBatchView toPolicyBreachBatchView(PolicyBreachBatch item) {
        return new PolicyBreachBatchView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Text.truncate(item.getOwnerId(), 64),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getEntityCode(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachBatchView> toPolicyBreachBatchViews(List<PolicyBreachBatch> items) {
        List<PolicyBreachBatchView> views = new ArrayList<>();
        for (PolicyBreachBatch item : items) {
            views.add(toPolicyBreachBatchView(item));
        }
        return views;
    }

    public static double sumPolicyBreachBatchView(PolicyBreachBatchView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedPrincipal + parsedExposure + (double) parsedExpiresAt;
    }
}
