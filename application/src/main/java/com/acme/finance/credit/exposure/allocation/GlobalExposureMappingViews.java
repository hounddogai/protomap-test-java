package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalExposureMappingViews {
    private GlobalExposureMappingViews() {}

    public static GlobalExposureMappingView toGlobalExposureMappingView(GlobalExposureMapping item) {
        return new GlobalExposureMappingView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getOwnerId(), 120),
                item.getTimezone(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalExposureMappingView> toGlobalExposureMappingViews(List<GlobalExposureMapping> items) {
        List<GlobalExposureMappingView> views = new ArrayList<>();
        for (GlobalExposureMapping item : items) {
            views.add(toGlobalExposureMappingView(item));
        }
        return views;
    }

    public static double sumGlobalExposureMappingView(GlobalExposureMappingView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedCost + parsedRate + (double) parsedCapacity;
    }
}
