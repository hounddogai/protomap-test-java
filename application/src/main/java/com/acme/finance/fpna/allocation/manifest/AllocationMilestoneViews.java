package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationMilestoneViews {
    private AllocationMilestoneViews() {}

    public static AllocationMilestoneView toAllocationMilestoneView(AllocationMilestone item) {
        return new AllocationMilestoneView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getLedgerCode(), 40),
                item.getCounterparty(),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getValueDate()),
                item.getChecksum(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getPriority()),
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
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return (double) parsedStartsAt + parsedInterestRate + (double) parsedValueDate;
    }
}
