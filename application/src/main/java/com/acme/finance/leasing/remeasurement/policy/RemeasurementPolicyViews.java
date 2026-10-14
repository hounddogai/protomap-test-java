package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementPolicyViews {
    private RemeasurementPolicyViews() {}

    public static RemeasurementPolicyView toRemeasurementPolicyView(RemeasurementPolicy item) {
        return new RemeasurementPolicyView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementPolicyView> toRemeasurementPolicyViews(List<RemeasurementPolicy> items) {
        List<RemeasurementPolicyView> views = new ArrayList<>();
        for (RemeasurementPolicy item : items) {
            views.add(toRemeasurementPolicyView(item));
        }
        return views;
    }

    public static double sumRemeasurementPolicyView(RemeasurementPolicyView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        return (double) parsedPriority + parsedApprovalLimit + (double) parsedCreatedAt;
    }
}
