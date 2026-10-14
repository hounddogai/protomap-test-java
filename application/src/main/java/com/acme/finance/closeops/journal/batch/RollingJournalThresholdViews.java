package com.acme.finance.closeops.journal.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingJournalThresholdViews {
    private RollingJournalThresholdViews() {}

    public static RollingJournalThresholdView toRollingJournalThresholdView(RollingJournalThreshold item) {
        return new RollingJournalThresholdView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getGraceDays()),
                item.getSource(),
                Text.truncate(item.getLedgerCode(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingJournalThresholdView> toRollingJournalThresholdViews(List<RollingJournalThreshold> items) {
        List<RollingJournalThresholdView> views = new ArrayList<>();
        for (RollingJournalThreshold item : items) {
            views.add(toRollingJournalThresholdView(item));
        }
        return views;
    }

    public static double sumRollingJournalThresholdView(RollingJournalThresholdView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedCost = Double.parseDouble(view.costText());
        return (double) parsedGraceDays + parsedCost;
    }
}
