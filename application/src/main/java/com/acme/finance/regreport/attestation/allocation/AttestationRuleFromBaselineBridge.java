package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.regreport.submission.submissionmetric.PendingSubmissionMetricPolicies;
import com.acme.finance.regreport.submission.submissionmetric.SubmissionBaseline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationRuleFromBaselineBridge {
    private AttestationRuleFromBaselineBridge() {}

    public static Map<String, Double> summarizeSubmissionBaselinesForRule(List<SubmissionBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationRule> deriveAttestationRulesFromBaseline(List<SubmissionBaseline> items) {
        List<AttestationRule> out = new ArrayList<>();
        for (SubmissionBaseline item : items) {
            AttestationRule derived = AttestationRules.newAttestationRule(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchAttestationRule(AttestationRule item) {
        return PendingSubmissionMetricPolicies.classifyPendingSubmissionMetric(item.netLoad());
    }
}
