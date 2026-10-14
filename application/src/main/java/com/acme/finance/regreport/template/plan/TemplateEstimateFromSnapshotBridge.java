package com.acme.finance.regreport.template.plan;

import com.acme.finance.regreport.submission.reservation.SubmissionSnapshot;
import com.acme.finance.regreport.submission.reservation.SubmissionSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateEstimateFromSnapshotBridge {
    private TemplateEstimateFromSnapshotBridge() {}

    public static Map<String, Double> summarizeSubmissionSnapshotsForEstimate(List<SubmissionSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateEstimate> deriveTemplateEstimatesFromSnapshot(List<SubmissionSnapshot> items) {
        List<TemplateEstimate> out = new ArrayList<>();
        for (SubmissionSnapshot item : items) {
            TemplateEstimate derived = TemplateEstimates.newTemplateEstimate(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveTemplateEstimate(TemplateEstimate item) {
        return SubmissionSnapshotPolicies.submissionSnapshotBucket(item.projectedExposure());
    }
}
