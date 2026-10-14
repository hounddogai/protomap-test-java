package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralSummaryViews {
    private CollateralSummaryViews() {}

    public static CollateralSummaryView toCollateralSummaryView(CollateralSummary item) {
        return new CollateralSummaryView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getName(),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Text.truncate(item.getDescription(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralSummaryView> toCollateralSummaryViews(List<CollateralSummary> items) {
        List<CollateralSummaryView> views = new ArrayList<>();
        for (CollateralSummary item : items) {
            views.add(toCollateralSummaryView(item));
        }
        return views;
    }

    public static double sumCollateralSummaryView(CollateralSummaryView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedFloorValue + parsedWeight + parsedExposure;
    }
}
