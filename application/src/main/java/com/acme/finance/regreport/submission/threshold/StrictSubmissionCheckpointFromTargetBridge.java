package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.regreport.template.estimate.TemplateTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictSubmissionCheckpointFromTargetBridge {
    private StrictSubmissionCheckpointFromTargetBridge() {}

    public static Map<String, Double> summarizeTemplateTargetsForCheckpoint(List<TemplateTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<StrictSubmissionCheckpoint> deriveStrictSubmissionCheckpointsFromTarget(List<TemplateTarget> items) {
        List<StrictSubmissionCheckpoint> out = new ArrayList<>();
        for (TemplateTarget item : items) {
            StrictSubmissionCheckpoint derived = StrictSubmissionCheckpoints.newStrictSubmissionCheckpoint(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }
}
