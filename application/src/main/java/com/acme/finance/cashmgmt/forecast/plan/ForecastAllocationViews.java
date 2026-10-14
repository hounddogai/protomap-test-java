package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastAllocationViews {
    private ForecastAllocationViews() {}

    public static ForecastAllocationView toForecastAllocationView(ForecastAllocation item) {
        return new ForecastAllocationView(
                item.getCode(),
                item.getTitle(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getCountry(),
                Text.truncate(item.getDescription(), 80),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getOwnerId(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastAllocationView> toForecastAllocationViews(List<ForecastAllocation> items) {
        List<ForecastAllocationView> views = new ArrayList<>();
        for (ForecastAllocation item : items) {
            views.add(toForecastAllocationView(item));
        }
        return views;
    }

    public static double sumForecastAllocationView(ForecastAllocationView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedFloorValue + (double) parsedDurationMinutes;
    }
}
