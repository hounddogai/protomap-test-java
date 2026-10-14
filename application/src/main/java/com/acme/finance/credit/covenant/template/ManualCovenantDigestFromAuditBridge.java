package com.acme.finance.credit.covenant.template;

import com.acme.finance.credit.rating.audit.RatingAudit;
import com.acme.finance.credit.rating.audit.RatingTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualCovenantDigestFromAuditBridge {
    private ManualCovenantDigestFromAuditBridge() {}

    public static Map<String, Double> summarizeRatingAuditsForDigest(List<RatingAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RatingAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualCovenantDigest> deriveManualCovenantDigestsFromAudit(List<RatingAudit> items) {
        List<ManualCovenantDigest> out = new ArrayList<>();
        for (RatingAudit item : items) {
            ManualCovenantDigest derived = ManualCovenantDigests.newManualCovenantDigest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateManualCovenantDigest(ManualCovenantDigest item) {
        return RatingTierPolicies.normalizeRatingTierCode(item.getCode());
    }
}
