package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingScenarioCycleViews {
    private RollingScenarioCycleViews() {}

    public static RollingScenarioCycleView toRollingScenarioCycleView(RollingScenarioCycle item) {
        return new RollingScenarioCycleView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getRegion(), 64),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingScenarioCycleView> toRollingScenarioCycleViews(List<RollingScenarioCycle> items) {
        List<RollingScenarioCycleView> views = new ArrayList<>();
        for (RollingScenarioCycle item : items) {
            views.add(toRollingScenarioCycleView(item));
        }
        return views;
    }

    public static double sumRollingScenarioCycleView(RollingScenarioCycleView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedCreatedAt + parsedAmount + parsedApprovalLimit;
    }
}
