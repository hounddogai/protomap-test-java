package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalJournalBundleViews {
    private SeasonalJournalBundleViews() {}

    public static SeasonalJournalBundleView toSeasonalJournalBundleView(SeasonalJournalBundle item) {
        return new SeasonalJournalBundleView(
                item.getCode(),
                item.getTitle(),
                item.getInvoiceRef(),
                Text.truncate(item.getSource(), 80),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalJournalBundleView> toSeasonalJournalBundleViews(List<SeasonalJournalBundle> items) {
        List<SeasonalJournalBundleView> views = new ArrayList<>();
        for (SeasonalJournalBundle item : items) {
            views.add(toSeasonalJournalBundleView(item));
        }
        return views;
    }

    public static double sumSeasonalJournalBundleView(SeasonalJournalBundleView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return (double) parsedGraceDays + (double) parsedSequence;
    }
}
