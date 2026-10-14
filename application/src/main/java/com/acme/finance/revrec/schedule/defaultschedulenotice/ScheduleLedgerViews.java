package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleLedgerViews {
    private ScheduleLedgerViews() {}

    public static ScheduleLedgerView toScheduleLedgerView(ScheduleLedger item) {
        return new ScheduleLedgerView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 120),
                item.getCountry(),
                item.getEntityCode(),
                item.getSource(),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getBatchSize()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleLedgerView> toScheduleLedgerViews(List<ScheduleLedger> items) {
        List<ScheduleLedgerView> views = new ArrayList<>();
        for (ScheduleLedger item : items) {
            views.add(toScheduleLedgerView(item));
        }
        return views;
    }

    public static double sumScheduleLedgerView(ScheduleLedgerView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedMaximum + (double) parsedBatchSize;
    }
}
