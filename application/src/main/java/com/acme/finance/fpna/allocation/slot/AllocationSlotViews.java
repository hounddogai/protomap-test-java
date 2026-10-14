package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationSlotViews {
    private AllocationSlotViews() {}

    public static AllocationSlotView toAllocationSlotView(AllocationSlot item) {
        return new AllocationSlotView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isActive()),
                Text.truncate(item.getCategory(), 64),
                item.getFiscalPeriod(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationSlotView> toAllocationSlotViews(List<AllocationSlot> items) {
        List<AllocationSlotView> views = new ArrayList<>();
        for (AllocationSlot item : items) {
            views.add(toAllocationSlotView(item));
        }
        return views;
    }

    public static double sumAllocationSlotView(AllocationSlotView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedAttempts + parsedTaxRate + parsedInterestRate;
    }
}
