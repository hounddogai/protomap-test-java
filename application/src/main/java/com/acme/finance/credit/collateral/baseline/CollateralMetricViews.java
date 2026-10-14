package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralMetricViews {
    private CollateralMetricViews() {}

    public static CollateralMetricView toCollateralMetricView(CollateralMetric item) {
        return new CollateralMetricView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.valueOf(item.isPinned()),
                item.getSource(),
                item.getRegion(),
                Integer.toString(item.getVersion()),
                item.getSummary(),
                Text.truncate(item.getCounterparty(), 40),
                Integer.toString(item.getExpiresAt()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralMetricView> toCollateralMetricViews(List<CollateralMetric> items) {
        List<CollateralMetricView> views = new ArrayList<>();
        for (CollateralMetric item : items) {
            views.add(toCollateralMetricView(item));
        }
        return views;
    }

    public static double sumCollateralMetricView(CollateralMetricView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedVersion + (double) parsedExpiresAt;
    }
}
