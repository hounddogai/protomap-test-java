package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalPoolThresholdViews {
    private SeasonalPoolThresholdViews() {}

    public static SeasonalPoolThresholdView toSeasonalPoolThresholdView(SeasonalPoolThreshold item) {
        return new SeasonalPoolThresholdView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getUnit(), 120),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getCounterparty(), 64),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalPoolThresholdView> toSeasonalPoolThresholdViews(List<SeasonalPoolThreshold> items) {
        List<SeasonalPoolThresholdView> views = new ArrayList<>();
        for (SeasonalPoolThreshold item : items) {
            views.add(toSeasonalPoolThresholdView(item));
        }
        return views;
    }

    public static double sumSeasonalPoolThresholdView(SeasonalPoolThresholdView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedRevision + parsedDiscount + (double) parsedValueDate;
    }
}
