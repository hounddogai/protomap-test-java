package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedScenarioMilestoneViews {
    private CappedScenarioMilestoneViews() {}

    public static CappedScenarioMilestoneView toCappedScenarioMilestoneView(CappedScenarioMilestone item) {
        return new CappedScenarioMilestoneView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getBatchSize()),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedScenarioMilestoneView> toCappedScenarioMilestoneViews(List<CappedScenarioMilestone> items) {
        List<CappedScenarioMilestoneView> views = new ArrayList<>();
        for (CappedScenarioMilestone item : items) {
            views.add(toCappedScenarioMilestoneView(item));
        }
        return views;
    }

    public static double sumCappedScenarioMilestoneView(CappedScenarioMilestoneView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedScore + (double) parsedBatchSize;
    }
}
