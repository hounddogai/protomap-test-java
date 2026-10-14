package com.acme.finance.credit.collateral.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralForecastViews {
    private CollateralForecastViews() {}

    public static CollateralForecastView toCollateralForecastView(CollateralForecast item) {
        return new CollateralForecastView(
                item.getCode(),
                item.getTitle(),
                item.getCategory(),
                Integer.toString(item.getRevision()),
                item.getSource(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralForecastView> toCollateralForecastViews(List<CollateralForecast> items) {
        List<CollateralForecastView> views = new ArrayList<>();
        for (CollateralForecast item : items) {
            views.add(toCollateralForecastView(item));
        }
        return views;
    }

    public static double sumCollateralForecastView(CollateralForecastView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedRevision + (double) parsedBatchSize + parsedApprovalLimit;
    }
}
