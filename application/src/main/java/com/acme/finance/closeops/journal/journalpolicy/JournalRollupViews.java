package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalRollupViews {
    private JournalRollupViews() {}

    public static JournalRollupView toJournalRollupView(JournalRollup item) {
        return new JournalRollupView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getExpiresAt()),
                item.getRegion(),
                Text.truncate(item.getTimezone(), 64),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getSegment(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalRollupView> toJournalRollupViews(List<JournalRollup> items) {
        List<JournalRollupView> views = new ArrayList<>();
        for (JournalRollup item : items) {
            views.add(toJournalRollupView(item));
        }
        return views;
    }

    public static double sumJournalRollupView(JournalRollupView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedInterestRate + (double) parsedUpdatedAt + (double) parsedExpiresAt;
    }
}
