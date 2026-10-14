package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.taxops.filing.filingadjustment.GlobalFilingAdjustment;
import com.acme.finance.taxops.filing.filingadjustment.RegionalFilingBaselinePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalFilingClaimFromAdjustmentBridge {
    private SeasonalFilingClaimFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeGlobalFilingAdjustmentsForClaim(List<GlobalFilingAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalFilingAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalFilingClaim> deriveSeasonalFilingClaimsFromAdjustment(List<GlobalFilingAdjustment> items) {
        List<SeasonalFilingClaim> out = new ArrayList<>();
        for (GlobalFilingAdjustment item : items) {
            SeasonalFilingClaim derived = SeasonalFilingClaims.newSeasonalFilingClaim(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeSeasonalFilingClaim(SeasonalFilingClaim item) {
        return RegionalFilingBaselinePolicies.regionalFilingBaselineWeight(1, true);
    }
}
