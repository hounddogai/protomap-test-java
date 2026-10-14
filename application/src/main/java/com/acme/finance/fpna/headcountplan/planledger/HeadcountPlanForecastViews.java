package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanForecastViews {
    private HeadcountPlanForecastViews() {}

    public static HeadcountPlanForecastView toHeadcountPlanForecastView(HeadcountPlanForecast item) {
        return new HeadcountPlanForecastView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getRegion(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanForecastView> toHeadcountPlanForecastViews(List<HeadcountPlanForecast> items) {
        List<HeadcountPlanForecastView> views = new ArrayList<>();
        for (HeadcountPlanForecast item : items) {
            views.add(toHeadcountPlanForecastView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanForecastView(HeadcountPlanForecastView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedFloorValue + parsedAmount + (double) parsedCreatedAt;
    }
}
