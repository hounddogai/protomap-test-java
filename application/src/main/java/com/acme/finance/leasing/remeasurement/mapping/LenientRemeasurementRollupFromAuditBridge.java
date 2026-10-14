package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.leasing.amortization.reservation.TieredAmortizationAudit;
import com.acme.finance.leasing.amortization.reservation.TieredAmortizationAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientRemeasurementRollupFromAuditBridge {
    private LenientRemeasurementRollupFromAuditBridge() {}

    public static Map<String, Double> summarizeTieredAmortizationAuditsForRollup(List<TieredAmortizationAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredAmortizationAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientRemeasurementRollup> deriveLenientRemeasurementRollupsFromAudit(List<TieredAmortizationAudit> items) {
        List<LenientRemeasurementRollup> out = new ArrayList<>();
        for (TieredAmortizationAudit item : items) {
            LenientRemeasurementRollup derived = LenientRemeasurementRollups.newLenientRemeasurementRollup(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyLenientRemeasurementRollup(LenientRemeasurementRollup item) {
        return TieredAmortizationAuditPolicies.normalizeTieredAmortizationAuditCode(item.getCode());
    }
}
