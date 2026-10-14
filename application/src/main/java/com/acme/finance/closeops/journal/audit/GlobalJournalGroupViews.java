package com.acme.finance.closeops.journal.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalJournalGroupViews {
    private GlobalJournalGroupViews() {}

    public static GlobalJournalGroupView toGlobalJournalGroupView(GlobalJournalGroup item) {
        return new GlobalJournalGroupView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalJournalGroupView> toGlobalJournalGroupViews(List<GlobalJournalGroup> items) {
        List<GlobalJournalGroupView> views = new ArrayList<>();
        for (GlobalJournalGroup item : items) {
            views.add(toGlobalJournalGroupView(item));
        }
        return views;
    }

    public static double sumGlobalJournalGroupView(GlobalJournalGroupView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedLimit = Integer.parseInt(view.limitText());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedVersion + (double) parsedLimit + parsedMargin;
    }
}
