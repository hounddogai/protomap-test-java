package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveWithholdingManifestViews {
    private AdaptiveWithholdingManifestViews() {}

    public static AdaptiveWithholdingManifestView toAdaptiveWithholdingManifestView(AdaptiveWithholdingManifest item) {
        return new AdaptiveWithholdingManifestView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Text.truncate(item.getCounterparty(), 80),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getTenorDays()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveWithholdingManifestView> toAdaptiveWithholdingManifestViews(List<AdaptiveWithholdingManifest> items) {
        List<AdaptiveWithholdingManifestView> views = new ArrayList<>();
        for (AdaptiveWithholdingManifest item : items) {
            views.add(toAdaptiveWithholdingManifestView(item));
        }
        return views;
    }

    public static double sumAdaptiveWithholdingManifestView(AdaptiveWithholdingManifestView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedRate = Double.parseDouble(view.rateText());
        return parsedScore + (double) parsedEndsAt + parsedRate;
    }
}
