package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.taxops.withholding.estimate.BatchedWithholdingEstimatePolicies;
import com.acme.finance.taxops.withholding.estimate.ScheduledWithholdingNotice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryProvisionSegmentFromNoticeBridge {
    private PrimaryProvisionSegmentFromNoticeBridge() {}

    public static Map<String, Double> summarizeScheduledWithholdingNoticesForSegment(List<ScheduledWithholdingNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledWithholdingNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryProvisionSegment> derivePrimaryProvisionSegmentsFromNotice(List<ScheduledWithholdingNotice> items) {
        List<PrimaryProvisionSegment> out = new ArrayList<>();
        for (ScheduledWithholdingNotice item : items) {
            PrimaryProvisionSegment derived = PrimaryProvisionSegments.newPrimaryProvisionSegment(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyPrimaryProvisionSegment(PrimaryProvisionSegment item) {
        return BatchedWithholdingEstimatePolicies.classifyBatchedWithholdingEstimate(item.measuredValue());
    }
}
