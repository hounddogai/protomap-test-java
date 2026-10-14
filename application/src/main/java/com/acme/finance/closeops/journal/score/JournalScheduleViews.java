package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalScheduleViews {
    private JournalScheduleViews() {}

    public static JournalScheduleView toJournalScheduleView(JournalSchedule item) {
        return new JournalScheduleView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Text.truncate(item.getCountry(), 64),
                Text.truncate(item.getGlAccount(), 40),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalScheduleView> toJournalScheduleViews(List<JournalSchedule> items) {
        List<JournalScheduleView> views = new ArrayList<>();
        for (JournalSchedule item : items) {
            views.add(toJournalScheduleView(item));
        }
        return views;
    }

    public static double sumJournalScheduleView(JournalScheduleView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedQuantity;
    }
}
