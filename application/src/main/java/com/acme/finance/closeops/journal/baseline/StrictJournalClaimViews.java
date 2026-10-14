package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictJournalClaimViews {
    private StrictJournalClaimViews() {}

    public static StrictJournalClaimView toStrictJournalClaimView(StrictJournalClaim item) {
        return new StrictJournalClaimView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getGlAccount(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictJournalClaimView> toStrictJournalClaimViews(List<StrictJournalClaim> items) {
        List<StrictJournalClaimView> views = new ArrayList<>();
        for (StrictJournalClaim item : items) {
            views.add(toStrictJournalClaimView(item));
        }
        return views;
    }

    public static double sumStrictJournalClaimView(StrictJournalClaimView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return parsedRatio + (double) parsedValueDate;
    }
}
