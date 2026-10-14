package com.acme.finance.credit.covenant.template;

import com.acme.finance.credit.creditline.notice.PendingCreditLineMilestone;
import com.acme.finance.credit.creditline.notice.PendingCreditLineMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualCovenantDigestFromMilestoneBridge {
    private ManualCovenantDigestFromMilestoneBridge() {}

    public static Map<String, Double> summarizePendingCreditLineMilestonesForDigest(List<PendingCreditLineMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingCreditLineMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ManualCovenantDigest> deriveManualCovenantDigestsFromMilestone(List<PendingCreditLineMilestone> items) {
        List<ManualCovenantDigest> out = new ArrayList<>();
        for (PendingCreditLineMilestone item : items) {
            ManualCovenantDigest derived = ManualCovenantDigests.newManualCovenantDigest(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankManualCovenantDigest(ManualCovenantDigest item) {
        return PendingCreditLineMilestonePolicies.classifyPendingCreditLineMilestone(item.effectiveValue());
    }
}
