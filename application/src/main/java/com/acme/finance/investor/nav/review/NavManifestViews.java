package com.acme.finance.investor.nav.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavManifestViews {
    private NavManifestViews() {}

    public static NavManifestView toNavManifestView(NavManifest item) {
        return new NavManifestView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getLedgerCode(), 40),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavManifestView> toNavManifestViews(List<NavManifest> items) {
        List<NavManifestView> views = new ArrayList<>();
        for (NavManifest item : items) {
            views.add(toNavManifestView(item));
        }
        return views;
    }

    public static double sumNavManifestView(NavManifestView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return (double) parsedUpdatedAt + (double) parsedStartsAt + parsedThreshold;
    }
}
