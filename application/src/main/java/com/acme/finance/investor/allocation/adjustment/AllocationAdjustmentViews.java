package com.acme.finance.investor.allocation.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationAdjustmentViews {
    private AllocationAdjustmentViews() {}

    public static AllocationAdjustmentView toAllocationAdjustmentView(AllocationAdjustment item) {
        return new AllocationAdjustmentView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 120),
                Text.truncate(item.getNotes(), 120),
                item.getRegion(),
                item.getLocale(),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationAdjustmentView> toAllocationAdjustmentViews(List<AllocationAdjustment> items) {
        List<AllocationAdjustmentView> views = new ArrayList<>();
        for (AllocationAdjustment item : items) {
            views.add(toAllocationAdjustmentView(item));
        }
        return views;
    }

    public static double sumAllocationAdjustmentView(AllocationAdjustmentView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedScore + (double) parsedRevision;
    }
}
