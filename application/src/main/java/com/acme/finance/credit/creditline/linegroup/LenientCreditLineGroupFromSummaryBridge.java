package com.acme.finance.credit.creditline.linegroup;

import com.acme.finance.credit.exposure.proposal.ExposureSummary;
import com.acme.finance.credit.exposure.proposal.ExposureSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientCreditLineGroupFromSummaryBridge {
    private LenientCreditLineGroupFromSummaryBridge() {}

    public static Map<String, Double> summarizeExposureSummariesForGroup(List<ExposureSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientCreditLineGroup> deriveLenientCreditLineGroupsFromSummary(List<ExposureSummary> items) {
        List<LenientCreditLineGroup> out = new ArrayList<>();
        for (ExposureSummary item : items) {
            LenientCreditLineGroup derived = LenientCreditLineGroups.newLenientCreditLineGroup(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateLenientCreditLineGroup(LenientCreditLineGroup item) {
        return ExposureSummaryPolicies.exposureSummaryBucket(item.netExposure());
    }
}
