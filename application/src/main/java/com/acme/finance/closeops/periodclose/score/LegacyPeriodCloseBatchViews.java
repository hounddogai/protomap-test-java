package com.acme.finance.closeops.periodclose.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyPeriodCloseBatchViews {
    private LegacyPeriodCloseBatchViews() {}

    public static LegacyPeriodCloseBatchView toLegacyPeriodCloseBatchView(LegacyPeriodCloseBatch item) {
        return new LegacyPeriodCloseBatchView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getContactEmail(), 80),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getBookingDate()),
                item.getTimezone(),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyPeriodCloseBatchView> toLegacyPeriodCloseBatchViews(List<LegacyPeriodCloseBatch> items) {
        List<LegacyPeriodCloseBatchView> views = new ArrayList<>();
        for (LegacyPeriodCloseBatch item : items) {
            views.add(toLegacyPeriodCloseBatchView(item));
        }
        return views;
    }

    public static double sumLegacyPeriodCloseBatchView(LegacyPeriodCloseBatchView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return parsedBudget + (double) parsedSequence + (double) parsedUpdatedAt;
    }
}
