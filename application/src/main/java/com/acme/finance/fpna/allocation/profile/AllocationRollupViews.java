package com.acme.finance.fpna.allocation.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationRollupViews {
    private AllocationRollupViews() {}

    public static AllocationRollupView toAllocationRollupView(AllocationRollup item) {
        return new AllocationRollupView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getFiscalPeriod(),
                item.getCategory(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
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
        double parsedRate = Double.parseDouble(view.rate());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedRate + (double) parsedGraceDays + parsedTaxRate;
    }
}
