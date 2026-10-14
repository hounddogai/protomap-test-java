package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledTaxReturnRecordViews {
    private ScheduledTaxReturnRecordViews() {}

    public static ScheduledTaxReturnRecordView toScheduledTaxReturnRecordView(ScheduledTaxReturnRecord item) {
        return new ScheduledTaxReturnRecordView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getUpdatedAt()),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledTaxReturnRecordView> toScheduledTaxReturnRecordViews(List<ScheduledTaxReturnRecord> items) {
        List<ScheduledTaxReturnRecordView> views = new ArrayList<>();
        for (ScheduledTaxReturnRecord item : items) {
            views.add(toScheduledTaxReturnRecordView(item));
        }
        return views;
    }

    public static double sumScheduledTaxReturnRecordView(ScheduledTaxReturnRecordView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedExpiresAt + (double) parsedPriority + (double) parsedStartsAt;
    }
}
