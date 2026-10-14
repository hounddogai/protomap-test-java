package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureProfileViews {
    private ExposureProfileViews() {}

    public static ExposureProfileView toExposureProfileView(ExposureProfile item) {
        return new ExposureProfileView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getDescription(),
                Integer.toString(item.getExpiresAt()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureProfileView> toExposureProfileViews(List<ExposureProfile> items) {
        List<ExposureProfileView> views = new ArrayList<>();
        for (ExposureProfile item : items) {
            views.add(toExposureProfileView(item));
        }
        return views;
    }

    public static double sumExposureProfileView(ExposureProfileView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return parsedFxRate + parsedCost + (double) parsedExpiresAt;
    }
}
