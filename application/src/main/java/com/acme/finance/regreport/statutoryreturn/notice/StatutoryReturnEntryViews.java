package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnEntryViews {
    private StatutoryReturnEntryViews() {}

    public static StatutoryReturnEntryView toStatutoryReturnEntryView(StatutoryReturnEntry item) {
        return new StatutoryReturnEntryView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Text.truncate(item.getCategory(), 40),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnEntryView> toStatutoryReturnEntryViews(List<StatutoryReturnEntry> items) {
        List<StatutoryReturnEntryView> views = new ArrayList<>();
        for (StatutoryReturnEntry item : items) {
            views.add(toStatutoryReturnEntryView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnEntryView(StatutoryReturnEntryView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedPriority + (double) parsedExpiresAt;
    }
}
