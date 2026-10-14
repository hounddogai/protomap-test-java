package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.cashmgmt.sweep.rollup.SweepDraftPolicies;
import com.acme.finance.cashmgmt.sweep.rollup.SweepRollup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientSweepAssignmentFromRollupBridge {
    private LenientSweepAssignmentFromRollupBridge() {}

    public static Map<String, Double> summarizeSweepRollupsForAssignment(List<SweepRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LenientSweepAssignment> deriveLenientSweepAssignmentsFromRollup(List<SweepRollup> items) {
        List<LenientSweepAssignment> out = new ArrayList<>();
        for (SweepRollup item : items) {
            LenientSweepAssignment derived = LenientSweepAssignments.newLenientSweepAssignment(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeLenientSweepAssignment(LenientSweepAssignment item) {
        return SweepDraftPolicies.classifySweepDraft(item.effectiveExposure());
    }
}
