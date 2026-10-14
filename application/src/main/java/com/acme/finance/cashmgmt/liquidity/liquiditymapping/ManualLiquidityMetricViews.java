package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualLiquidityMetricViews {
    private ManualLiquidityMetricViews() {}

    public static ManualLiquidityMetricView toManualLiquidityMetricView(ManualLiquidityMetric item) {
        return new ManualLiquidityMetricView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getCostCenter(), 40),
                item.getContactEmail(),
                Text.truncate(item.getLocale(), 40),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getCountry(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualLiquidityMetricView> toManualLiquidityMetricViews(List<ManualLiquidityMetric> items) {
        List<ManualLiquidityMetricView> views = new ArrayList<>();
        for (ManualLiquidityMetric item : items) {
            views.add(toManualLiquidityMetricView(item));
        }
        return views;
    }

    public static double sumManualLiquidityMetricView(ManualLiquidityMetricView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedAmount = Double.parseDouble(view.amountText());
        return (double) parsedRetries + (double) parsedBatchSize + parsedAmount;
    }
}
