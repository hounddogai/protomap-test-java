package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveJournalAdjustmentViews {
    private AdaptiveJournalAdjustmentViews() {}

    public static AdaptiveJournalAdjustmentView toAdaptiveJournalAdjustmentView(AdaptiveJournalAdjustment item) {
        return new AdaptiveJournalAdjustmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getGlAccount(),
                Integer.toString(item.getCapacity()),
                item.getInvoiceRef(),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getLabel(), 64),
                item.getUnit(),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveJournalAdjustmentView> toAdaptiveJournalAdjustmentViews(List<AdaptiveJournalAdjustment> items) {
        List<AdaptiveJournalAdjustmentView> views = new ArrayList<>();
        for (AdaptiveJournalAdjustment item : items) {
            views.add(toAdaptiveJournalAdjustmentView(item));
        }
        return views;
    }

    public static double sumAdaptiveJournalAdjustmentView(AdaptiveJournalAdjustmentView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return parsedThreshold + (double) parsedCapacity + (double) parsedStartsAt;
    }
}
