package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationSummaryViews {
    private AllocationSummaryViews() {}

    public static AllocationSummaryView toAllocationSummaryView(AllocationSummary item) {
        return new AllocationSummaryView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getExternalRef(),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationSummaryView> toAllocationSummaryViews(List<AllocationSummary> items) {
        List<AllocationSummaryView> views = new ArrayList<>();
        for (AllocationSummary item : items) {
            views.add(toAllocationSummaryView(item));
        }
        return views;
    }

    public static double sumAllocationSummaryView(AllocationSummaryView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedDiscount;
    }
}
