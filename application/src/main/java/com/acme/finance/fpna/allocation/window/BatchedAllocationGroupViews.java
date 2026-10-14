package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedAllocationGroupViews {
    private BatchedAllocationGroupViews() {}

    public static BatchedAllocationGroupView toBatchedAllocationGroupView(BatchedAllocationGroup item) {
        return new BatchedAllocationGroupView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedAllocationGroupView> toBatchedAllocationGroupViews(List<BatchedAllocationGroup> items) {
        List<BatchedAllocationGroupView> views = new ArrayList<>();
        for (BatchedAllocationGroup item : items) {
            views.add(toBatchedAllocationGroupView(item));
        }
        return views;
    }

    public static double sumBatchedAllocationGroupView(BatchedAllocationGroupView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        return parsedRatio + parsedMaximum;
    }
}
