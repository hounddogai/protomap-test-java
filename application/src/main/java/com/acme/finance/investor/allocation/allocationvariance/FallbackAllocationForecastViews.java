package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackAllocationForecastViews {
    private FallbackAllocationForecastViews() {}

    public static FallbackAllocationForecastView toFallbackAllocationForecastView(FallbackAllocationForecast item) {
        return new FallbackAllocationForecastView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getChecksum(), 64),
                Text.truncate(item.getRegion(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackAllocationForecastView> toFallbackAllocationForecastViews(List<FallbackAllocationForecast> items) {
        List<FallbackAllocationForecastView> views = new ArrayList<>();
        for (FallbackAllocationForecast item : items) {
            views.add(toFallbackAllocationForecastView(item));
        }
        return views;
    }

    public static double sumFallbackAllocationForecastView(FallbackAllocationForecastView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedFloorValue + (double) parsedQuantity;
    }
}
