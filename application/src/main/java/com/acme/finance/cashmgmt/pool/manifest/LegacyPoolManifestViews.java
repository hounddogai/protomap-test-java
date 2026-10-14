package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyPoolManifestViews {
    private LegacyPoolManifestViews() {}

    public static LegacyPoolManifestView toLegacyPoolManifestView(LegacyPoolManifest item) {
        return new LegacyPoolManifestView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 80),
                Text.truncate(item.getEntityCode(), 64),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getCounterparty(), 80),
                item.getLedgerCode(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getLocale(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyPoolManifestView> toLegacyPoolManifestViews(List<LegacyPoolManifest> items) {
        List<LegacyPoolManifestView> views = new ArrayList<>();
        for (LegacyPoolManifest item : items) {
            views.add(toLegacyPoolManifestView(item));
        }
        return views;
    }

    public static double sumLegacyPoolManifestView(LegacyPoolManifestView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedLimit = Integer.parseInt(view.limitText());
        return (double) parsedAttempts + (double) parsedQuantity + (double) parsedLimit;
    }
}
