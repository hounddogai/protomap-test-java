package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyExposureVarianceViews {
    private LegacyExposureVarianceViews() {}

    public static LegacyExposureVarianceView toLegacyExposureVarianceView(LegacyExposureVariance item) {
        return new LegacyExposureVarianceView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getSource(), 40),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyExposureVarianceView> toLegacyExposureVarianceViews(List<LegacyExposureVariance> items) {
        List<LegacyExposureVarianceView> views = new ArrayList<>();
        for (LegacyExposureVariance item : items) {
            views.add(toLegacyExposureVarianceView(item));
        }
        return views;
    }

    public static double sumLegacyExposureVarianceView(LegacyExposureVarianceView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedVersion + (double) parsedValueDate + (double) parsedWindowDays;
    }
}
