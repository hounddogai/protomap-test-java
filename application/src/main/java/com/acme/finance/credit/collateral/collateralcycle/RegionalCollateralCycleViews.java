package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalCollateralCycleViews {
    private RegionalCollateralCycleViews() {}

    public static RegionalCollateralCycleView toRegionalCollateralCycleView(RegionalCollateralCycle item) {
        return new RegionalCollateralCycleView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Text.truncate(item.getInvoiceRef(), 120),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getChecksum(),
                Integer.toString(item.getVersion()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalCollateralCycleView> toRegionalCollateralCycleViews(List<RegionalCollateralCycle> items) {
        List<RegionalCollateralCycleView> views = new ArrayList<>();
        for (RegionalCollateralCycle item : items) {
            views.add(toRegionalCollateralCycleView(item));
        }
        return views;
    }

    public static double sumRegionalCollateralCycleView(RegionalCollateralCycleView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedVersion = Integer.parseInt(view.versionText());
        return parsedWeight + parsedMaximum + (double) parsedVersion;
    }
}
