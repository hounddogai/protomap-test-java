package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveFilingManifestViews {
    private AdaptiveFilingManifestViews() {}

    public static AdaptiveFilingManifestView toAdaptiveFilingManifestView(AdaptiveFilingManifest item) {
        return new AdaptiveFilingManifestView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getCounterparty(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveFilingManifestView> toAdaptiveFilingManifestViews(List<AdaptiveFilingManifest> items) {
        List<AdaptiveFilingManifestView> views = new ArrayList<>();
        for (AdaptiveFilingManifest item : items) {
            views.add(toAdaptiveFilingManifestView(item));
        }
        return views;
    }

    public static double sumAdaptiveFilingManifestView(AdaptiveFilingManifestView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedEndsAt + (double) parsedWindowDays;
    }
}
