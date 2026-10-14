package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.leasing.rightofuse.rollup.ScheduledRightOfUseAssignment;
import com.acme.finance.leasing.rightofuse.rollup.ScheduledRightOfUseAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientRightOfUseSlotFromAssignmentBridge {
    private LenientRightOfUseSlotFromAssignmentBridge() {}

    public static Map<String, Double> summarizeScheduledRightOfUseAssignmentsForSlot(List<ScheduledRightOfUseAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledRightOfUseAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientRightOfUseSlot> deriveLenientRightOfUseSlotsFromAssignment(List<ScheduledRightOfUseAssignment> items) {
        List<LenientRightOfUseSlot> out = new ArrayList<>();
        for (ScheduledRightOfUseAssignment item : items) {
            LenientRightOfUseSlot derived = LenientRightOfUseSlots.newLenientRightOfUseSlot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceLenientRightOfUseSlotExtra(LenientRightOfUseSlot item) {
        return ScheduledRightOfUseAssignmentPolicies.scheduledRightOfUseAssignmentWeight(8, true);
    }
}
