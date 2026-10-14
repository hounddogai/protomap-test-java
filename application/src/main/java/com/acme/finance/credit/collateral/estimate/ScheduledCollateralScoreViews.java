package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledCollateralScoreViews {
    private ScheduledCollateralScoreViews() {}

    public static ScheduledCollateralScoreView toScheduledCollateralScoreView(ScheduledCollateralScore item) {
        return new ScheduledCollateralScoreView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getUnit(), 80),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getCategory(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledCollateralScoreView> toScheduledCollateralScoreViews(List<ScheduledCollateralScore> items) {
        List<ScheduledCollateralScoreView> views = new ArrayList<>();
        for (ScheduledCollateralScore item : items) {
            views.add(toScheduledCollateralScoreView(item));
        }
        return views;
    }

    public static double sumScheduledCollateralScoreView(ScheduledCollateralScoreView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        return parsedWeight;
    }
}
