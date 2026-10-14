package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedNexusProfileViews {
    private CappedNexusProfileViews() {}

    public static CappedNexusProfileView toCappedNexusProfileView(CappedNexusProfile item) {
        return new CappedNexusProfileView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Integer.toString(item.getStartsAt()),
                item.getChannel(),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getDescription(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedNexusProfileView> toCappedNexusProfileViews(List<CappedNexusProfile> items) {
        List<CappedNexusProfileView> views = new ArrayList<>();
        for (CappedNexusProfile item : items) {
            views.add(toCappedNexusProfileView(item));
        }
        return views;
    }

    public static double sumCappedNexusProfileView(CappedNexusProfileView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedStartsAt + (double) parsedCreatedAt + parsedMargin;
    }
}
