package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureBundleViews {
    private ExposureBundleViews() {}

    public static ExposureBundleView toExposureBundleView(ExposureBundle item) {
        return new ExposureBundleView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getSegment(), 64),
                item.getCountry(),
                Integer.toString(item.getDurationMinutes()),
                item.getChecksum(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureBundleView> toExposureBundleViews(List<ExposureBundle> items) {
        List<ExposureBundleView> views = new ArrayList<>();
        for (ExposureBundle item : items) {
            views.add(toExposureBundleView(item));
        }
        return views;
    }

    public static double sumExposureBundleView(ExposureBundleView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedCost + (double) parsedDurationMinutes + parsedScore;
    }
}
