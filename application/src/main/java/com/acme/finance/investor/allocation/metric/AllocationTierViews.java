package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationTierViews {
    private AllocationTierViews() {}

    public static AllocationTierView toAllocationTierView(AllocationTier item) {
        return new AllocationTierView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                item.getInvoiceRef(),
                Integer.toString(item.getRevision()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationTierView> toAllocationTierViews(List<AllocationTier> items) {
        List<AllocationTierView> views = new ArrayList<>();
        for (AllocationTier item : items) {
            views.add(toAllocationTierView(item));
        }
        return views;
    }

    public static double sumAllocationTierView(AllocationTierView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedRevision;
    }
}
