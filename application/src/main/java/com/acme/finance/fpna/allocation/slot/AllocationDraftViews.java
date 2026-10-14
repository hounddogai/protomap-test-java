package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationDraftViews {
    private AllocationDraftViews() {}

    public static AllocationDraftView toAllocationDraftView(AllocationDraft item) {
        return new AllocationDraftView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                Text.truncate(item.getTitle(), 64),
                item.getChannel(),
                item.getTimezone(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationDraftView> toAllocationDraftViews(List<AllocationDraft> items) {
        List<AllocationDraftView> views = new ArrayList<>();
        for (AllocationDraft item : items) {
            views.add(toAllocationDraftView(item));
        }
        return views;
    }

    public static double sumAllocationDraftView(AllocationDraftView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
