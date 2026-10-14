package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationRollupViews {
    private AllocationRollupViews() {}

    public static AllocationRollupView toAllocationRollupView(AllocationRollup item) {
        return new AllocationRollupView(
                item.getCode(),
                item.getName(),
                item.getCostCenter(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getLedgerCode(), 64),
                item.getNotes(),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationRollupView> toAllocationRollupViews(List<AllocationRollup> items) {
        List<AllocationRollupView> views = new ArrayList<>();
        for (AllocationRollup item : items) {
            views.add(toAllocationRollupView(item));
        }
        return views;
    }

    public static double sumAllocationRollupView(AllocationRollupView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedCreatedAt + parsedPrincipal + parsedWeight;
    }
}
