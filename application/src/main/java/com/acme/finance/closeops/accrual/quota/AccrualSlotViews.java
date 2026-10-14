package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualSlotViews {
    private AccrualSlotViews() {}

    public static AccrualSlotView toAccrualSlotView(AccrualSlot item) {
        return new AccrualSlotView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getPriority()),
                item.getCategory(),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualSlotView> toAccrualSlotViews(List<AccrualSlot> items) {
        List<AccrualSlotView> views = new ArrayList<>();
        for (AccrualSlot item : items) {
            views.add(toAccrualSlotView(item));
        }
        return views;
    }

    public static double sumAccrualSlotView(AccrualSlotView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedApprovalLimit + (double) parsedPriority;
    }
}
