package com.acme.finance.credit.collateral.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalCollateralCycleViews {
    private SeasonalCollateralCycleViews() {}

    public static SeasonalCollateralCycleView toSeasonalCollateralCycleView(SeasonalCollateralCycle item) {
        return new SeasonalCollateralCycleView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getEntityCode(), 40),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalCollateralCycleView> toSeasonalCollateralCycleViews(List<SeasonalCollateralCycle> items) {
        List<SeasonalCollateralCycleView> views = new ArrayList<>();
        for (SeasonalCollateralCycle item : items) {
            views.add(toSeasonalCollateralCycleView(item));
        }
        return views;
    }

    public static double sumSeasonalCollateralCycleView(SeasonalCollateralCycleView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        return parsedExposure;
    }
}
