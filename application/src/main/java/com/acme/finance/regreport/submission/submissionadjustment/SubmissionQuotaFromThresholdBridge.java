package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.regreport.validation.mapping.CappedValidationThreshold;
import com.acme.finance.regreport.validation.mapping.CappedValidationThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionQuotaFromThresholdBridge {
    private SubmissionQuotaFromThresholdBridge() {}

    public static Map<String, Double> summarizeCappedValidationThresholdsForQuota(List<CappedValidationThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedValidationThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionQuota> deriveSubmissionQuotasFromThreshold(List<CappedValidationThreshold> items) {
        List<SubmissionQuota> out = new ArrayList<>();
        for (CappedValidationThreshold item : items) {
            SubmissionQuota derived = SubmissionQuotas.newSubmissionQuota(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeSubmissionQuota(SubmissionQuota item) {
        return CappedValidationThresholdPolicies.normalizeCappedValidationThresholdCode(item.getCode());
    }
}
