package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredExposureBundleViews {
    private TieredExposureBundleViews() {}

    public static TieredExposureBundleView toTieredExposureBundleView(TieredExposureBundle item) {
        return new TieredExposureBundleView(
                item.getCode(),
                item.getName(),
                item.getChannel(),
                Text.truncate(item.getCategory(), 40),
                Text.truncate(item.getSegment(), 64),
                item.getCostCenter(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredExposureBundleView> toTieredExposureBundleViews(List<TieredExposureBundle> items) {
        List<TieredExposureBundleView> views = new ArrayList<>();
        for (TieredExposureBundle item : items) {
            views.add(toTieredExposureBundleView(item));
        }
        return views;
    }

    public static double sumTieredExposureBundleView(TieredExposureBundleView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedDurationMinutes;
    }
}
