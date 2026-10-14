package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyNexusEntryViews {
    private LegacyNexusEntryViews() {}

    public static LegacyNexusEntryView toLegacyNexusEntryView(LegacyNexusEntry item) {
        return new LegacyNexusEntryView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Text.truncate(item.getChannel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyNexusEntryView> toLegacyNexusEntryViews(List<LegacyNexusEntry> items) {
        List<LegacyNexusEntryView> views = new ArrayList<>();
        for (LegacyNexusEntry item : items) {
            views.add(toLegacyNexusEntryView(item));
        }
        return views;
    }

    public static double sumLegacyNexusEntryView(LegacyNexusEntryView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedDiscount = Double.parseDouble(view.discountText());
        return parsedScore + parsedMaximum + parsedDiscount;
    }
}
