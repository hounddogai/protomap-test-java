package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastManifestViews {
    private ForecastManifestViews() {}

    public static ForecastManifestView toForecastManifestView(ForecastManifest item) {
        return new ForecastManifestView(
                item.getCode(),
                item.getName(),
                item.getContactEmail(),
                item.getCategory(),
                Text.truncate(item.getChecksum(), 80),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastManifestView> toForecastManifestViews(List<ForecastManifest> items) {
        List<ForecastManifestView> views = new ArrayList<>();
        for (ForecastManifest item : items) {
            views.add(toForecastManifestView(item));
        }
        return views;
    }

    public static double sumForecastManifestView(ForecastManifestView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
