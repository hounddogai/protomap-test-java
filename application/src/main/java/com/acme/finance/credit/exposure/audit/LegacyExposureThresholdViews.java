package com.acme.finance.credit.exposure.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyExposureThresholdViews {
    private LegacyExposureThresholdViews() {}

    public static LegacyExposureThresholdView toLegacyExposureThresholdView(LegacyExposureThreshold item) {
        return new LegacyExposureThresholdView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getOwnerId(),
                Text.truncate(item.getPhone(), 40),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getDurationMinutes()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyExposureThresholdView> toLegacyExposureThresholdViews(List<LegacyExposureThreshold> items) {
        List<LegacyExposureThresholdView> views = new ArrayList<>();
        for (LegacyExposureThreshold item : items) {
            views.add(toLegacyExposureThresholdView(item));
        }
        return views;
    }

    public static double sumLegacyExposureThresholdView(LegacyExposureThresholdView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedWindowDays + parsedDiscount + (double) parsedUpdatedAt;
    }
}
