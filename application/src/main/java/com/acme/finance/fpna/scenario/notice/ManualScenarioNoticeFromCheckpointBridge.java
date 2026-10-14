package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.fpna.headcountplan.ledger.HeadcountPlanCheckpoint;
import com.acme.finance.fpna.headcountplan.ledger.HeadcountPlanMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualScenarioNoticeFromCheckpointBridge {
    private ManualScenarioNoticeFromCheckpointBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanCheckpointsForNotice(List<HeadcountPlanCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ManualScenarioNotice> deriveManualScenarioNoticesFromCheckpoint(List<HeadcountPlanCheckpoint> items) {
        List<ManualScenarioNotice> out = new ArrayList<>();
        for (HeadcountPlanCheckpoint item : items) {
            ManualScenarioNotice derived = ManualScenarioNotices.newManualScenarioNotice(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeManualScenarioNotice(ManualScenarioNotice item) {
        return HeadcountPlanMetricPolicies.normalizeHeadcountPlanMetricCode(item.getCode());
    }
}
