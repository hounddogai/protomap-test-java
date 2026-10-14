package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationRecordViews {
    private AllocationRecordViews() {}

    public static AllocationRecordView toAllocationRecordView(AllocationRecord item) {
        return new AllocationRecordView(
                item.getCode(),
                item.getTitle(),
                item.getFiscalPeriod(),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationRecordView> toAllocationRecordViews(List<AllocationRecord> items) {
        List<AllocationRecordView> views = new ArrayList<>();
        for (AllocationRecord item : items) {
            views.add(toAllocationRecordView(item));
        }
        return views;
    }

    public static double sumAllocationRecordView(AllocationRecordView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedMargin;
    }
}
