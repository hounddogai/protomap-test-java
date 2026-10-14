package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.leasing.rightofuse.mapping.CappedRightOfUseSlot;
import com.acme.finance.leasing.rightofuse.mapping.RegionalRightOfUseMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyRightOfUseAuditFromSlotBridge {
    private LegacyRightOfUseAuditFromSlotBridge() {}

    public static Map<String, Double> summarizeCappedRightOfUseSlotsForAudit(List<CappedRightOfUseSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedRightOfUseSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyRightOfUseAudit> deriveLegacyRightOfUseAuditsFromSlot(List<CappedRightOfUseSlot> items) {
        List<LegacyRightOfUseAudit> out = new ArrayList<>();
        for (CappedRightOfUseSlot item : items) {
            LegacyRightOfUseAudit derived = LegacyRightOfUseAudits.newLegacyRightOfUseAudit(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double matchLegacyRightOfUseAudit(LegacyRightOfUseAudit item) {
        return RegionalRightOfUseMappingPolicies.regionalRightOfUseMappingWeight(1, true);
    }
}
