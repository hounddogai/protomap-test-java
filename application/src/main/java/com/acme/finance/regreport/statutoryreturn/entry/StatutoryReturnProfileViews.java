package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnProfileViews {
    private StatutoryReturnProfileViews() {}

    public static StatutoryReturnProfileView toStatutoryReturnProfileView(StatutoryReturnProfile item) {
        return new StatutoryReturnProfileView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                item.getLocale(),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Text.truncate(item.getEntityCode(), 80),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnProfileView> toStatutoryReturnProfileViews(List<StatutoryReturnProfile> items) {
        List<StatutoryReturnProfileView> views = new ArrayList<>();
        for (StatutoryReturnProfile item : items) {
            views.add(toStatutoryReturnProfileView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnProfileView(StatutoryReturnProfileView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedStartsAt + parsedPrincipal;
    }
}
