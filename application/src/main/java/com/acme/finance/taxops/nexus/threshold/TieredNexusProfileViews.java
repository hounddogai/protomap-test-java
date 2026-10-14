package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredNexusProfileViews {
    private TieredNexusProfileViews() {}

    public static TieredNexusProfileView toTieredNexusProfileView(TieredNexusProfile item) {
        return new TieredNexusProfileView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.isVisible()),
                item.getCurrency(),
                Integer.toString(item.getValueDate()),
                item.getGlAccount(),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredNexusProfileView> toTieredNexusProfileViews(List<TieredNexusProfile> items) {
        List<TieredNexusProfileView> views = new ArrayList<>();
        for (TieredNexusProfile item : items) {
            views.add(toTieredNexusProfileView(item));
        }
        return views;
    }

    public static double sumTieredNexusProfileView(TieredNexusProfileView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedPrincipal + (double) parsedValueDate + (double) parsedCreatedAt;
    }
}
