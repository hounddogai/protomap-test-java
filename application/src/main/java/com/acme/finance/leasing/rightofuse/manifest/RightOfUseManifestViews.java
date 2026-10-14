package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseManifestViews {
    private RightOfUseManifestViews() {}

    public static RightOfUseManifestView toRightOfUseManifestView(RightOfUseManifest item) {
        return new RightOfUseManifestView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isVisible()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseManifestView> toRightOfUseManifestViews(List<RightOfUseManifest> items) {
        List<RightOfUseManifestView> views = new ArrayList<>();
        for (RightOfUseManifest item : items) {
            views.add(toRightOfUseManifestView(item));
        }
        return views;
    }

    public static double sumRightOfUseManifestView(RightOfUseManifestView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedMinimum;
    }
}
