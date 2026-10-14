package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedJournalPreferenceViews {
    private WeightedJournalPreferenceViews() {}

    public static WeightedJournalPreferenceView toWeightedJournalPreferenceView(WeightedJournalPreference item) {
        return new WeightedJournalPreferenceView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedJournalPreferenceView> toWeightedJournalPreferenceViews(List<WeightedJournalPreference> items) {
        List<WeightedJournalPreferenceView> views = new ArrayList<>();
        for (WeightedJournalPreference item : items) {
            views.add(toWeightedJournalPreferenceView(item));
        }
        return views;
    }

    public static double sumWeightedJournalPreferenceView(WeightedJournalPreferenceView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedWindowDays + (double) parsedSequence + (double) parsedTenorDays;
    }
}
