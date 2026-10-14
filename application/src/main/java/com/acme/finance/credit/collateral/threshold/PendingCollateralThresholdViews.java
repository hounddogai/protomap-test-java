package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingCollateralThresholdViews {
    private PendingCollateralThresholdViews() {}

    public static PendingCollateralThresholdView toPendingCollateralThresholdView(PendingCollateralThreshold item) {
        return new PendingCollateralThresholdView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getRegion(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingCollateralThresholdView> toPendingCollateralThresholdViews(List<PendingCollateralThreshold> items) {
        List<PendingCollateralThresholdView> views = new ArrayList<>();
        for (PendingCollateralThreshold item : items) {
            views.add(toPendingCollateralThresholdView(item));
        }
        return views;
    }

    public static double sumPendingCollateralThresholdView(PendingCollateralThresholdView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedExposure = Double.parseDouble(view.exposureText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedAttempts + parsedExposure + (double) parsedCapacity;
    }
}
