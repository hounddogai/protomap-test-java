package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingJournalClaimViews {
    private RollingJournalClaimViews() {}

    public static RollingJournalClaimView toRollingJournalClaimView(RollingJournalClaim item) {
        return new RollingJournalClaimView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getValueDate()),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingJournalClaimView> toRollingJournalClaimViews(List<RollingJournalClaim> items) {
        List<RollingJournalClaimView> views = new ArrayList<>();
        for (RollingJournalClaim item : items) {
            views.add(toRollingJournalClaimView(item));
        }
        return views;
    }

    public static double sumRollingJournalClaimView(RollingJournalClaimView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedBudget + (double) parsedValueDate;
    }
}
