package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalFilingManifestViews {
    private SeasonalFilingManifestViews() {}

    public static SeasonalFilingManifestView toSeasonalFilingManifestView(SeasonalFilingManifest item) {
        return new SeasonalFilingManifestView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getNotes(),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getDurationMinutes()),
                item.getSummary(),
                Text.truncate(item.getName(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalFilingManifestView> toSeasonalFilingManifestViews(List<SeasonalFilingManifest> items) {
        List<SeasonalFilingManifestView> views = new ArrayList<>();
        for (SeasonalFilingManifest item : items) {
            views.add(toSeasonalFilingManifestView(item));
        }
        return views;
    }

    public static double sumSeasonalFilingManifestView(SeasonalFilingManifestView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedInterestRate + (double) parsedValueDate + (double) parsedDurationMinutes;
    }
}
