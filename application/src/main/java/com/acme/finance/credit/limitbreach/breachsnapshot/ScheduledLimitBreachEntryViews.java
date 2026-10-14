package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledLimitBreachEntryViews {
    private ScheduledLimitBreachEntryViews() {}

    public static ScheduledLimitBreachEntryView toScheduledLimitBreachEntryView(ScheduledLimitBreachEntry item) {
        return new ScheduledLimitBreachEntryView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getValueDate()),
                item.getFiscalPeriod(),
                Text.truncate(item.getInvoiceRef(), 120),
                Integer.toString(item.getCapacity()),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledLimitBreachEntryView> toScheduledLimitBreachEntryViews(List<ScheduledLimitBreachEntry> items) {
        List<ScheduledLimitBreachEntryView> views = new ArrayList<>();
        for (ScheduledLimitBreachEntry item : items) {
            views.add(toScheduledLimitBreachEntryView(item));
        }
        return views;
    }

    public static double sumScheduledLimitBreachEntryView(ScheduledLimitBreachEntryView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedValueDate + (double) parsedCapacity + parsedRate;
    }
}
