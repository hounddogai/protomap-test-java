package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalJournalDraftViews {
    private SeasonalJournalDraftViews() {}

    public static SeasonalJournalDraftView toSeasonalJournalDraftView(SeasonalJournalDraft item) {
        return new SeasonalJournalDraftView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getStartsAt()),
                item.getName(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalJournalDraftView> toSeasonalJournalDraftViews(List<SeasonalJournalDraft> items) {
        List<SeasonalJournalDraftView> views = new ArrayList<>();
        for (SeasonalJournalDraft item : items) {
            views.add(toSeasonalJournalDraftView(item));
        }
        return views;
    }

    public static double sumSeasonalJournalDraftView(SeasonalJournalDraftView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return (double) parsedDurationMinutes + (double) parsedStartsAt + (double) parsedUpdatedAt;
    }
}
