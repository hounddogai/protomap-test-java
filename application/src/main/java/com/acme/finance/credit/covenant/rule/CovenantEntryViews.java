package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantEntryViews {
    private CovenantEntryViews() {}

    public static CovenantEntryView toCovenantEntryView(CovenantEntry item) {
        return new CovenantEntryView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Text.truncate(item.getSource(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantEntryView> toCovenantEntryViews(List<CovenantEntry> items) {
        List<CovenantEntryView> views = new ArrayList<>();
        for (CovenantEntry item : items) {
            views.add(toCovenantEntryView(item));
        }
        return views;
    }

    public static double sumCovenantEntryView(CovenantEntryView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedRevision = Integer.parseInt(view.revisionText());
        return parsedMinimum + (double) parsedRevision;
    }
}
