package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalConsolidationRollupViews {
    private SeasonalConsolidationRollupViews() {}

    public static SeasonalConsolidationRollupView toSeasonalConsolidationRollupView(SeasonalConsolidationRollup item) {
        return new SeasonalConsolidationRollupView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 64),
                item.getSource(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalConsolidationRollupView> toSeasonalConsolidationRollupViews(List<SeasonalConsolidationRollup> items) {
        List<SeasonalConsolidationRollupView> views = new ArrayList<>();
        for (SeasonalConsolidationRollup item : items) {
            views.add(toSeasonalConsolidationRollupView(item));
        }
        return views;
    }

    public static double sumSeasonalConsolidationRollupView(SeasonalConsolidationRollupView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return (double) parsedValueDate + parsedMaximum + parsedRatio;
    }
}
