package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredCashPositionManifestViews {
    private TieredCashPositionManifestViews() {}

    public static TieredCashPositionManifestView toTieredCashPositionManifestView(TieredCashPositionManifest item) {
        return new TieredCashPositionManifestView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getCapacity()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredCashPositionManifestView> toTieredCashPositionManifestViews(List<TieredCashPositionManifest> items) {
        List<TieredCashPositionManifestView> views = new ArrayList<>();
        for (TieredCashPositionManifest item : items) {
            views.add(toTieredCashPositionManifestView(item));
        }
        return views;
    }

    public static double sumTieredCashPositionManifestView(TieredCashPositionManifestView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedFxRate + (double) parsedCapacity;
    }
}
