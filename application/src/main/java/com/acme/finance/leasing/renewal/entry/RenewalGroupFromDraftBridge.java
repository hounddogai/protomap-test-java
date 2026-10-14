package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.leasing.rightofuse.draft.RightOfUseDraft;
import com.acme.finance.leasing.rightofuse.draft.RightOfUseRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalGroupFromDraftBridge {
    private RenewalGroupFromDraftBridge() {}

    public static Map<String, Double> summarizeRightOfUseDraftsForGroup(List<RightOfUseDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalGroup> deriveRenewalGroupsFromDraft(List<RightOfUseDraft> items) {
        List<RenewalGroup> out = new ArrayList<>();
        for (RightOfUseDraft item : items) {
            RenewalGroup derived = RenewalGroups.newRenewalGroup(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleRenewalGroup(RenewalGroup item) {
        return RightOfUseRecordPolicies.rightOfUseRecordWeight(1, true);
    }
}
