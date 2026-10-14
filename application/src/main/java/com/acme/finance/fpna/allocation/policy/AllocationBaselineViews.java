package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationBaselineViews {
    private AllocationBaselineViews() {}

    public static AllocationBaselineView toAllocationBaselineView(AllocationBaseline item) {
        return new AllocationBaselineView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getPhone(),
                Text.truncate(item.getUnit(), 80),
                item.getTimezone(),
                Integer.toString(item.getWindowDays()),
                item.getLocale(),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationBaselineView> toAllocationBaselineViews(List<AllocationBaseline> items) {
        List<AllocationBaselineView> views = new ArrayList<>();
        for (AllocationBaseline item : items) {
            views.add(toAllocationBaselineView(item));
        }
        return views;
    }

    public static double sumAllocationBaselineView(AllocationBaselineView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedAmount + (double) parsedWindowDays;
    }
}
