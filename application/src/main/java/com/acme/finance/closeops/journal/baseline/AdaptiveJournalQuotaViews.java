package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveJournalQuotaViews {
    private AdaptiveJournalQuotaViews() {}

    public static AdaptiveJournalQuotaView toAdaptiveJournalQuotaView(AdaptiveJournalQuota item) {
        return new AdaptiveJournalQuotaView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getLedgerCode(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveJournalQuotaView> toAdaptiveJournalQuotaViews(List<AdaptiveJournalQuota> items) {
        List<AdaptiveJournalQuotaView> views = new ArrayList<>();
        for (AdaptiveJournalQuota item : items) {
            views.add(toAdaptiveJournalQuotaView(item));
        }
        return views;
    }

    public static double sumAdaptiveJournalQuotaView(AdaptiveJournalQuotaView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedFxRate + parsedRatio + (double) parsedCapacity;
    }
}
