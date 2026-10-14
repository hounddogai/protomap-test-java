package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyStatutoryReturnEntryViews {
    private LegacyStatutoryReturnEntryViews() {}

    public static LegacyStatutoryReturnEntryView toLegacyStatutoryReturnEntryView(LegacyStatutoryReturnEntry item) {
        return new LegacyStatutoryReturnEntryView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRetries()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getTimezone(),
                item.getNotes(),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyStatutoryReturnEntryView> toLegacyStatutoryReturnEntryViews(List<LegacyStatutoryReturnEntry> items) {
        List<LegacyStatutoryReturnEntryView> views = new ArrayList<>();
        for (LegacyStatutoryReturnEntry item : items) {
            views.add(toLegacyStatutoryReturnEntryView(item));
        }
        return views;
    }

    public static double sumLegacyStatutoryReturnEntryView(LegacyStatutoryReturnEntryView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedRetries + parsedInterestRate;
    }
}
