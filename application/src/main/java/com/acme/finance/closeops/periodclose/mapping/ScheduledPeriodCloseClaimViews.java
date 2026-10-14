package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledPeriodCloseClaimViews {
    private ScheduledPeriodCloseClaimViews() {}

    public static ScheduledPeriodCloseClaimView toScheduledPeriodCloseClaimView(ScheduledPeriodCloseClaim item) {
        return new ScheduledPeriodCloseClaimView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getSource(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getSequence()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledPeriodCloseClaimView> toScheduledPeriodCloseClaimViews(List<ScheduledPeriodCloseClaim> items) {
        List<ScheduledPeriodCloseClaimView> views = new ArrayList<>();
        for (ScheduledPeriodCloseClaim item : items) {
            views.add(toScheduledPeriodCloseClaimView(item));
        }
        return views;
    }

    public static double sumScheduledPeriodCloseClaimView(ScheduledPeriodCloseClaimView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return parsedCost + parsedRate + (double) parsedSequence;
    }
}
