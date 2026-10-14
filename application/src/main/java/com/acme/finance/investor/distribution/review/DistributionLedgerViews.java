package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionLedgerViews {
    private DistributionLedgerViews() {}

    public static DistributionLedgerView toDistributionLedgerView(DistributionLedger item) {
        return new DistributionLedgerView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.isArchived()),
                item.getName(),
                item.getChannel(),
                Integer.toString(item.getDurationMinutes()),
                item.getNotes(),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionLedgerView> toDistributionLedgerViews(List<DistributionLedger> items) {
        List<DistributionLedgerView> views = new ArrayList<>();
        for (DistributionLedger item : items) {
            views.add(toDistributionLedgerView(item));
        }
        return views;
    }

    public static double sumDistributionLedgerView(DistributionLedgerView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        return (double) parsedRetries + (double) parsedDurationMinutes;
    }
}
