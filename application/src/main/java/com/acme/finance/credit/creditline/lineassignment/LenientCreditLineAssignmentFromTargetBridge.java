package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.credit.covenant.covenantrecord.LegacyCovenantTarget;
import com.acme.finance.credit.covenant.covenantrecord.ManualCovenantRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientCreditLineAssignmentFromTargetBridge {
    private LenientCreditLineAssignmentFromTargetBridge() {}

    public static Map<String, Double> summarizeLegacyCovenantTargetsForAssignment(List<LegacyCovenantTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyCovenantTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LenientCreditLineAssignment> deriveLenientCreditLineAssignmentsFromTarget(List<LegacyCovenantTarget> items) {
        List<LenientCreditLineAssignment> out = new ArrayList<>();
        for (LegacyCovenantTarget item : items) {
            LenientCreditLineAssignment derived = LenientCreditLineAssignments.newLenientCreditLineAssignment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeLenientCreditLineAssignment(LenientCreditLineAssignment item) {
        return ManualCovenantRecordPolicies.normalizeManualCovenantRecordCode(item.getCode());
    }
}
