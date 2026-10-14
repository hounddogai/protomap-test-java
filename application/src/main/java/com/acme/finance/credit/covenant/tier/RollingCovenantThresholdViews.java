package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingCovenantThresholdViews {
    private RollingCovenantThresholdViews() {}

    public static RollingCovenantThresholdView toRollingCovenantThresholdView(RollingCovenantThreshold item) {
        return new RollingCovenantThresholdView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getTitle(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingCovenantThresholdView> toRollingCovenantThresholdViews(List<RollingCovenantThreshold> items) {
        List<RollingCovenantThresholdView> views = new ArrayList<>();
        for (RollingCovenantThreshold item : items) {
            views.add(toRollingCovenantThresholdView(item));
        }
        return views;
    }

    public static double sumRollingCovenantThresholdView(RollingCovenantThresholdView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedExpiresAt + (double) parsedBatchSize;
    }
}
