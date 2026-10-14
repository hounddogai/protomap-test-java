package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredPlanVersionRuleViews {
    private TieredPlanVersionRuleViews() {}

    public static TieredPlanVersionRuleView toTieredPlanVersionRuleView(TieredPlanVersionRule item) {
        return new TieredPlanVersionRuleView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getLabel(), 40),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredPlanVersionRuleView> toTieredPlanVersionRuleViews(List<TieredPlanVersionRule> items) {
        List<TieredPlanVersionRuleView> views = new ArrayList<>();
        for (TieredPlanVersionRule item : items) {
            views.add(toTieredPlanVersionRuleView(item));
        }
        return views;
    }

    public static double sumTieredPlanVersionRuleView(TieredPlanVersionRuleView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedWindowDays + (double) parsedBatchSize + (double) parsedRevision;
    }
}
