package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.fpna.variance.notice.DefaultVarianceEntry;
import com.acme.finance.fpna.variance.notice.DefaultVarianceEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioAgreementFromEntryBridge {
    private ScenarioAgreementFromEntryBridge() {}

    public static Map<String, Double> summarizeDefaultVarianceEntriesForAgreement(List<DefaultVarianceEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultVarianceEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioAgreement> deriveScenarioAgreementsFromEntry(List<DefaultVarianceEntry> items) {
        List<ScenarioAgreement> out = new ArrayList<>();
        for (DefaultVarianceEntry item : items) {
            ScenarioAgreement derived = ScenarioAgreements.newScenarioAgreement(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitScenarioAgreement(ScenarioAgreement item) {
        return DefaultVarianceEntryPolicies.classifyDefaultVarianceEntry(item.adjustedExposure());
    }
}
