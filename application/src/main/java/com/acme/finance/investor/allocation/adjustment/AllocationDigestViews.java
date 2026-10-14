package com.acme.finance.investor.allocation.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationDigestViews {
    private AllocationDigestViews() {}

    public static AllocationDigestView toAllocationDigestView(AllocationDigest item) {
        return new AllocationDigestView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getReviewer(), 40),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationDigestView> toAllocationDigestViews(List<AllocationDigest> items) {
        List<AllocationDigestView> views = new ArrayList<>();
        for (AllocationDigest item : items) {
            views.add(toAllocationDigestView(item));
        }
        return views;
    }

    public static double sumAllocationDigestView(AllocationDigestView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedGraceDays + (double) parsedSequence + (double) parsedValueDate;
    }
}
