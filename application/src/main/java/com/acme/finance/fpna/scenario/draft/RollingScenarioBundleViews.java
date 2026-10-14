package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingScenarioBundleViews {
    private RollingScenarioBundleViews() {}

    public static RollingScenarioBundleView toRollingScenarioBundleView(RollingScenarioBundle item) {
        return new RollingScenarioBundleView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getVersion()),
                item.getTimezone(),
                Text.truncate(item.getOwnerId(), 40),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingScenarioBundleView> toRollingScenarioBundleViews(List<RollingScenarioBundle> items) {
        List<RollingScenarioBundleView> views = new ArrayList<>();
        for (RollingScenarioBundle item : items) {
            views.add(toRollingScenarioBundleView(item));
        }
        return views;
    }

    public static double sumRollingScenarioBundleView(RollingScenarioBundleView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedRetries = Integer.parseInt(view.retriesText());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedVersion + (double) parsedRetries + parsedAmount;
    }
}
