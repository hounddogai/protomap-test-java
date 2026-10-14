package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalGroupViews {
    private JournalGroupViews() {}

    public static JournalGroupView toJournalGroupView(JournalGroup item) {
        return new JournalGroupView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getVersion()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getExternalRef(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalGroupView> toJournalGroupViews(List<JournalGroup> items) {
        List<JournalGroupView> views = new ArrayList<>();
        for (JournalGroup item : items) {
            views.add(toJournalGroupView(item));
        }
        return views;
    }

    public static double sumJournalGroupView(JournalGroupView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedVersion + parsedCeiling + (double) parsedCapacity;
    }
}
