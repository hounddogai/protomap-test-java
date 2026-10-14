package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationBatchViews {
    private AllocationBatchViews() {}

    public static AllocationBatchView toAllocationBatchView(AllocationBatch item) {
        return new AllocationBatchView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getCountry(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationBatchView> toAllocationBatchViews(List<AllocationBatch> items) {
        List<AllocationBatchView> views = new ArrayList<>();
        for (AllocationBatch item : items) {
            views.add(toAllocationBatchView(item));
        }
        return views;
    }

    public static double sumAllocationBatchView(AllocationBatchView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedCeiling + (double) parsedSequence;
    }
}
