package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualJournalAdjustmentViews {
    private ManualJournalAdjustmentViews() {}

    public static ManualJournalAdjustmentView toManualJournalAdjustmentView(ManualJournalAdjustment item) {
        return new ManualJournalAdjustmentView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualJournalAdjustmentView> toManualJournalAdjustmentViews(List<ManualJournalAdjustment> items) {
        List<ManualJournalAdjustmentView> views = new ArrayList<>();
        for (ManualJournalAdjustment item : items) {
            views.add(toManualJournalAdjustmentView(item));
        }
        return views;
    }

    public static double sumManualJournalAdjustmentView(ManualJournalAdjustmentView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return parsedScore + parsedRate + (double) parsedQuantity;
    }
}
