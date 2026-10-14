package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionCycleViews {
    private ProvisionCycleViews() {}

    public static ProvisionCycleView toProvisionCycleView(ProvisionCycle item) {
        return new ProvisionCycleView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionCycleView> toProvisionCycleViews(List<ProvisionCycle> items) {
        List<ProvisionCycleView> views = new ArrayList<>();
        for (ProvisionCycle item : items) {
            views.add(toProvisionCycleView(item));
        }
        return views;
    }

    public static double sumProvisionCycleView(ProvisionCycleView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedCreatedAt + (double) parsedQuantity + parsedApprovalLimit;
    }
}
