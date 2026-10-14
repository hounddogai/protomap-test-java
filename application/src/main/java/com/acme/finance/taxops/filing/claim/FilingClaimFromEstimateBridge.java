package com.acme.finance.taxops.filing.claim;

import com.acme.finance.taxops.filing.estimate.FilingEstimate;
import com.acme.finance.taxops.filing.estimate.GlobalFilingForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingClaimFromEstimateBridge {
    private FilingClaimFromEstimateBridge() {}

    public static Map<String, Double> summarizeFilingEstimatesForClaim(List<FilingEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FilingClaim> deriveFilingClaimsFromEstimate(List<FilingEstimate> items) {
        List<FilingClaim> out = new ArrayList<>();
        for (FilingEstimate item : items) {
            FilingClaim derived = FilingClaims.newFilingClaim(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeFilingClaim(FilingClaim item) {
        return GlobalFilingForecastPolicies.normalizeGlobalFilingForecastCode(item.getCode());
    }
}
