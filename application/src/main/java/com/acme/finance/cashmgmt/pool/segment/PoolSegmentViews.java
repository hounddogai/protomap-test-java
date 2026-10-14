package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolSegmentViews {
    private PoolSegmentViews() {}

    public static PoolSegmentView toPoolSegmentView(PoolSegment item) {
        return new PoolSegmentView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 64),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getInvoiceRef(), 64),
                String.valueOf(item.isArchived()),
                item.getLedgerCode(),
                item.getCurrency(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolSegmentView> toPoolSegmentViews(List<PoolSegment> items) {
        List<PoolSegmentView> views = new ArrayList<>();
        for (PoolSegment item : items) {
            views.add(toPoolSegmentView(item));
        }
        return views;
    }

    public static double sumPoolSegmentView(PoolSegmentView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedValueDate + parsedWeight;
    }
}
