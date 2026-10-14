package com.acme.finance.closeops.journal.target;

import com.acme.finance.closeops.journal.forecast.RollingJournalClaim;
import com.acme.finance.closeops.journal.forecast.RollingJournalForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalJournalBundleFromClaimBridge {
    private SeasonalJournalBundleFromClaimBridge() {}

    public static Map<String, Double> summarizeRollingJournalClaimsForBundle(List<RollingJournalClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingJournalClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalJournalBundle> deriveSeasonalJournalBundlesFromClaim(List<RollingJournalClaim> items) {
        List<SeasonalJournalBundle> out = new ArrayList<>();
        for (RollingJournalClaim item : items) {
            SeasonalJournalBundle derived = SeasonalJournalBundles.newSeasonalJournalBundle(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computeSeasonalJournalBundle(SeasonalJournalBundle item) {
        return RollingJournalForecastPolicies.rollingJournalForecastWeight(7, true);
    }
}
