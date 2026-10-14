package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredPolicyBreachScoreViews {
    private TieredPolicyBreachScoreViews() {}

    public static TieredPolicyBreachScoreView toTieredPolicyBreachScoreView(TieredPolicyBreachScore item) {
        return new TieredPolicyBreachScoreView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getDescription(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredPolicyBreachScoreView> toTieredPolicyBreachScoreViews(List<TieredPolicyBreachScore> items) {
        List<TieredPolicyBreachScoreView> views = new ArrayList<>();
        for (TieredPolicyBreachScore item : items) {
            views.add(toTieredPolicyBreachScoreView(item));
        }
        return views;
    }

    public static double sumTieredPolicyBreachScoreView(TieredPolicyBreachScoreView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedVersion + (double) parsedEndsAt + (double) parsedDurationMinutes;
    }
}
