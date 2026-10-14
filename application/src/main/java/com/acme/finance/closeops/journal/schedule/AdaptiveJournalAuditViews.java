package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveJournalAuditViews {
    private AdaptiveJournalAuditViews() {}

    public static AdaptiveJournalAuditView toAdaptiveJournalAuditView(AdaptiveJournalAudit item) {
        return new AdaptiveJournalAuditView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getCountry(),
                item.getTitle(),
                Text.truncate(item.getRegion(), 40),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveJournalAuditView> toAdaptiveJournalAuditViews(List<AdaptiveJournalAudit> items) {
        List<AdaptiveJournalAuditView> views = new ArrayList<>();
        for (AdaptiveJournalAudit item : items) {
            views.add(toAdaptiveJournalAuditView(item));
        }
        return views;
    }

    public static double sumAdaptiveJournalAuditView(AdaptiveJournalAuditView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return parsedMinimum + parsedFxRate;
    }
}
