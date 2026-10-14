package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralManifestViews {
    private CollateralManifestViews() {}

    public static CollateralManifestView toCollateralManifestView(CollateralManifest item) {
        return new CollateralManifestView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getName(),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getCurrency(), 120),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralManifestView> toCollateralManifestViews(List<CollateralManifest> items) {
        List<CollateralManifestView> views = new ArrayList<>();
        for (CollateralManifest item : items) {
            views.add(toCollateralManifestView(item));
        }
        return views;
    }

    public static double sumCollateralManifestView(CollateralManifestView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedWindowDays + parsedMargin + (double) parsedCreatedAt;
    }
}
