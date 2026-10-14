package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyPlanVersionRollupViews {
    private LegacyPlanVersionRollupViews() {}

    public static LegacyPlanVersionRollupView toLegacyPlanVersionRollupView(LegacyPlanVersionRollup item) {
        return new LegacyPlanVersionRollupView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getTitle(),
                Text.truncate(item.getChannel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getRegion(),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getReviewer(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyPlanVersionRollupView> toLegacyPlanVersionRollupViews(List<LegacyPlanVersionRollup> items) {
        List<LegacyPlanVersionRollupView> views = new ArrayList<>();
        for (LegacyPlanVersionRollup item : items) {
            views.add(toLegacyPlanVersionRollupView(item));
        }
        return views;
    }

    public static double sumLegacyPlanVersionRollupView(LegacyPlanVersionRollupView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedCost + parsedCeiling + (double) parsedEndsAt;
    }
}
