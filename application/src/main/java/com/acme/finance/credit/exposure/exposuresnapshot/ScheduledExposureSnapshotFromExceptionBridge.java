package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.credit.creditline.checkpoint.CreditLineCheckpointPolicies;
import com.acme.finance.credit.creditline.checkpoint.CreditLineException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledExposureSnapshotFromExceptionBridge {
    private ScheduledExposureSnapshotFromExceptionBridge() {}

    public static Map<String, Double> summarizeCreditLineExceptionsForSnapshot(List<CreditLineException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledExposureSnapshot> deriveScheduledExposureSnapshotsFromException(List<CreditLineException> items) {
        List<ScheduledExposureSnapshot> out = new ArrayList<>();
        for (CreditLineException item : items) {
            ScheduledExposureSnapshot derived = ScheduledExposureSnapshots.newScheduledExposureSnapshot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveScheduledExposureSnapshot(ScheduledExposureSnapshot item) {
        return CreditLineCheckpointPolicies.classifyCreditLineCheckpoint(item.effectiveVolume());
    }
}
