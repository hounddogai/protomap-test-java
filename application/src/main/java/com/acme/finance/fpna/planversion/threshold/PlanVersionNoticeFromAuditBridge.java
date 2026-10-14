package com.acme.finance.fpna.planversion.threshold;

import com.acme.finance.fpna.scenario.audit.ScenarioAdjustmentPolicies;
import com.acme.finance.fpna.scenario.audit.ScenarioAudit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PlanVersionNoticeFromAuditBridge {
    private PlanVersionNoticeFromAuditBridge() {}

    public static Map<String, Double> summarizeScenarioAuditsForNotice(List<ScenarioAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PlanVersionNotice> derivePlanVersionNoticesFromAudit(List<ScenarioAudit> items) {
        List<PlanVersionNotice> out = new ArrayList<>();
        for (ScenarioAudit item : items) {
            PlanVersionNotice derived = PlanVersionNotices.newPlanVersionNotice(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double matchPlanVersionNoticeExtra(PlanVersionNotice item) {
        return ScenarioAdjustmentPolicies.scenarioAdjustmentWeight(9, true);
    }
}
