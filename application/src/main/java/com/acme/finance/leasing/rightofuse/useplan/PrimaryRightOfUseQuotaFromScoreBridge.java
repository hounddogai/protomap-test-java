package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.leasing.remeasurement.score.RemeasurementScore;
import com.acme.finance.leasing.remeasurement.score.RemeasurementScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryRightOfUseQuotaFromScoreBridge {
    private PrimaryRightOfUseQuotaFromScoreBridge() {}

    public static Map<String, Double> summarizeRemeasurementScoresForQuota(List<RemeasurementScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryRightOfUseQuota> derivePrimaryRightOfUseQuotasFromScore(List<RemeasurementScore> items) {
        List<PrimaryRightOfUseQuota> out = new ArrayList<>();
        for (RemeasurementScore item : items) {
            PrimaryRightOfUseQuota derived = PrimaryRightOfUseQuotas.newPrimaryRightOfUseQuota(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignPrimaryRightOfUseQuota(PrimaryRightOfUseQuota item) {
        return RemeasurementScorePolicies.classifyRemeasurementScore(item.effectiveValue());
    }
}
