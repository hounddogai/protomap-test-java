package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalSweepThresholdViews {
    private SeasonalSweepThresholdViews() {}

    public static SeasonalSweepThresholdView toSeasonalSweepThresholdView(SeasonalSweepThreshold item) {
        return new SeasonalSweepThresholdView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Text.truncate(item.getInvoiceRef(), 64),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getContactEmail(), 64),
                Integer.toString(item.getRevision()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalSweepThresholdView> toSeasonalSweepThresholdViews(List<SeasonalSweepThreshold> items) {
        List<SeasonalSweepThresholdView> views = new ArrayList<>();
        for (SeasonalSweepThreshold item : items) {
            views.add(toSeasonalSweepThresholdView(item));
        }
        return views;
    }

    public static double sumSeasonalSweepThresholdView(SeasonalSweepThresholdView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return (double) parsedVersion + (double) parsedRevision + parsedCeiling;
    }
}
