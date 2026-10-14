package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationReservationViews {
    private AllocationReservationViews() {}

    public static AllocationReservationView toAllocationReservationView(AllocationReservation item) {
        return new AllocationReservationView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getFiscalPeriod(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationReservationView> toAllocationReservationViews(List<AllocationReservation> items) {
        List<AllocationReservationView> views = new ArrayList<>();
        for (AllocationReservation item : items) {
            views.add(toAllocationReservationView(item));
        }
        return views;
    }

    public static double sumAllocationReservationView(AllocationReservationView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedCost + parsedExposure + parsedApprovalLimit;
    }
}
