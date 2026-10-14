package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledAllocationClaimViews {
    private ScheduledAllocationClaimViews() {}

    public static ScheduledAllocationClaimView toScheduledAllocationClaimView(ScheduledAllocationClaim item) {
        return new ScheduledAllocationClaimView(
                item.getCode(),
                item.getTitle(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getLedgerCode(),
                item.getNotes(),
                item.getPhone(),
                Text.truncate(item.getTimezone(), 64),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Text.truncate(item.getCounterparty(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledAllocationClaimView> toScheduledAllocationClaimViews(List<ScheduledAllocationClaim> items) {
        List<ScheduledAllocationClaimView> views = new ArrayList<>();
        for (ScheduledAllocationClaim item : items) {
            views.add(toScheduledAllocationClaimView(item));
        }
        return views;
    }

    public static double sumScheduledAllocationClaimView(ScheduledAllocationClaimView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedDiscount + (double) parsedCapacity + parsedMaximum;
    }
}
