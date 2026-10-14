package com.acme.finance.credit.exposure.defaultexposurebundle;

import com.acme.finance.credit.covenant.covenanttarget.PrimaryCovenantAudit;
import com.acme.finance.credit.covenant.covenanttarget.PrimaryCovenantAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureCheckpointFromAuditBridge {
    private ExposureCheckpointFromAuditBridge() {}

    public static Map<String, Double> summarizePrimaryCovenantAuditsForCheckpoint(List<PrimaryCovenantAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryCovenantAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureCheckpoint> deriveExposureCheckpointsFromAudit(List<PrimaryCovenantAudit> items) {
        List<ExposureCheckpoint> out = new ArrayList<>();
        for (PrimaryCovenantAudit item : items) {
            ExposureCheckpoint derived = ExposureCheckpoints.newExposureCheckpoint(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileExposureCheckpoint(ExposureCheckpoint item) {
        return PrimaryCovenantAuditPolicies.normalizePrimaryCovenantAuditCode(item.getCode());
    }
}
