package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledConsolidationClaimViews {
    private ScheduledConsolidationClaimViews() {}

    public static ScheduledConsolidationClaimView toScheduledConsolidationClaimView(ScheduledConsolidationClaim item) {
        return new ScheduledConsolidationClaimView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getDescription(),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getEntityCode(), 64),
                item.getOwnerId(),
                item.getLabel(),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledConsolidationClaimView> toScheduledConsolidationClaimViews(List<ScheduledConsolidationClaim> items) {
        List<ScheduledConsolidationClaimView> views = new ArrayList<>();
        for (ScheduledConsolidationClaim item : items) {
            views.add(toScheduledConsolidationClaimView(item));
        }
        return views;
    }

    public static double sumScheduledConsolidationClaimView(ScheduledConsolidationClaimView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedLimit + (double) parsedAttempts + parsedMinimum;
    }
}
