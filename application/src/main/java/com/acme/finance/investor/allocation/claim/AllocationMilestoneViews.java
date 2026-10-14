package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationMilestoneViews {
    private AllocationMilestoneViews() {}

    public static AllocationMilestoneView toAllocationMilestoneView(AllocationMilestone item) {
        return new AllocationMilestoneView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getTimezone(),
                Text.truncate(item.getRegion(), 40),
                item.getInvoiceRef(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationMilestoneView> toAllocationMilestoneViews(List<AllocationMilestone> items) {
        List<AllocationMilestoneView> views = new ArrayList<>();
        for (AllocationMilestone item : items) {
            views.add(toAllocationMilestoneView(item));
        }
        return views;
    }

    public static double sumAllocationMilestoneView(AllocationMilestoneView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
