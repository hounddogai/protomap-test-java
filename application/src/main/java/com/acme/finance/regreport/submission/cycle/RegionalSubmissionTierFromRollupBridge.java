package com.acme.finance.regreport.submission.cycle;

import com.acme.finance.regreport.template.profile.PrimaryTemplateReviewPolicies;
import com.acme.finance.regreport.template.profile.TemplateRollup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalSubmissionTierFromRollupBridge {
    private RegionalSubmissionTierFromRollupBridge() {}

    public static Map<String, Double> summarizeTemplateRollupsForTier(List<TemplateRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalSubmissionTier> deriveRegionalSubmissionTiersFromRollup(List<TemplateRollup> items) {
        List<RegionalSubmissionTier> out = new ArrayList<>();
        for (TemplateRollup item : items) {
            RegionalSubmissionTier derived = RegionalSubmissionTiers.newRegionalSubmissionTier(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double mergeRegionalSubmissionTier(RegionalSubmissionTier item) {
        return PrimaryTemplateReviewPolicies.primaryTemplateReviewWeight(7, true);
    }
}
