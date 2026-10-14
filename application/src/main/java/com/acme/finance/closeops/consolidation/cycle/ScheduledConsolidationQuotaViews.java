package com.acme.finance.closeops.consolidation.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledConsolidationQuotaViews {
    private ScheduledConsolidationQuotaViews() {}

    public static ScheduledConsolidationQuotaView toScheduledConsolidationQuotaView(ScheduledConsolidationQuota item) {
        return new ScheduledConsolidationQuotaView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledConsolidationQuotaView> toScheduledConsolidationQuotaViews(List<ScheduledConsolidationQuota> items) {
        List<ScheduledConsolidationQuotaView> views = new ArrayList<>();
        for (ScheduledConsolidationQuota item : items) {
            views.add(toScheduledConsolidationQuotaView(item));
        }
        return views;
    }

    public static double sumScheduledConsolidationQuotaView(ScheduledConsolidationQuotaView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedWeight = Double.parseDouble(view.weightText());
        return (double) parsedSequence + parsedMargin + parsedWeight;
    }
}
