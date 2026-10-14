package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedJournalPolicyViews {
    private WeightedJournalPolicyViews() {}

    public static WeightedJournalPolicyView toWeightedJournalPolicyView(WeightedJournalPolicy item) {
        return new WeightedJournalPolicyView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getChecksum(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedJournalPolicyView> toWeightedJournalPolicyViews(List<WeightedJournalPolicy> items) {
        List<WeightedJournalPolicyView> views = new ArrayList<>();
        for (WeightedJournalPolicy item : items) {
            views.add(toWeightedJournalPolicyView(item));
        }
        return views;
    }

    public static double sumWeightedJournalPolicyView(WeightedJournalPolicyView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedRate + (double) parsedValueDate;
    }
}
