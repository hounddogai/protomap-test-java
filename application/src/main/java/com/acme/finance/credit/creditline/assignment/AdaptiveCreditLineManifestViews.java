package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveCreditLineManifestViews {
    private AdaptiveCreditLineManifestViews() {}

    public static AdaptiveCreditLineManifestView toAdaptiveCreditLineManifestView(AdaptiveCreditLineManifest item) {
        return new AdaptiveCreditLineManifestView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getSegment(),
                String.valueOf(item.isApproved()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveCreditLineManifestView> toAdaptiveCreditLineManifestViews(List<AdaptiveCreditLineManifest> items) {
        List<AdaptiveCreditLineManifestView> views = new ArrayList<>();
        for (AdaptiveCreditLineManifest item : items) {
            views.add(toAdaptiveCreditLineManifestView(item));
        }
        return views;
    }

    public static double sumAdaptiveCreditLineManifestView(AdaptiveCreditLineManifestView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedScore = Double.parseDouble(view.scoreText());
        return (double) parsedExpiresAt + parsedExposure + parsedScore;
    }
}
