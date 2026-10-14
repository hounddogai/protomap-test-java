package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledFilingLedgerViews {
    private ScheduledFilingLedgerViews() {}

    public static ScheduledFilingLedgerView toScheduledFilingLedgerView(ScheduledFilingLedger item) {
        return new ScheduledFilingLedgerView(
                item.getCode(),
                item.getTitle(),
                item.getRegion(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getLimit()),
                item.getOwnerId(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledFilingLedgerView> toScheduledFilingLedgerViews(List<ScheduledFilingLedger> items) {
        List<ScheduledFilingLedgerView> views = new ArrayList<>();
        for (ScheduledFilingLedger item : items) {
            views.add(toScheduledFilingLedgerView(item));
        }
        return views;
    }

    public static double sumScheduledFilingLedgerView(ScheduledFilingLedgerView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedLimit = Integer.parseInt(view.limitText());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedPriority + (double) parsedLimit + parsedDiscount;
    }
}
