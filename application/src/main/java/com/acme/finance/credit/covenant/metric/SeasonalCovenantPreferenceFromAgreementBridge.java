package com.acme.finance.credit.covenant.metric;

import com.acme.finance.credit.collateral.snapshot.CollateralAgreement;
import com.acme.finance.credit.collateral.snapshot.CollateralSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalCovenantPreferenceFromAgreementBridge {
    private SeasonalCovenantPreferenceFromAgreementBridge() {}

    public static Map<String, Double> summarizeCollateralAgreementsForPreference(List<CollateralAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalCovenantPreference> deriveSeasonalCovenantPreferencesFromAgreement(List<CollateralAgreement> items) {
        List<SeasonalCovenantPreference> out = new ArrayList<>();
        for (CollateralAgreement item : items) {
            SeasonalCovenantPreference derived = SeasonalCovenantPreferences.newSeasonalCovenantPreference(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignSeasonalCovenantPreference(SeasonalCovenantPreference item) {
        return CollateralSnapshotPolicies.normalizeCollateralSnapshotCode(item.getCode());
    }
}
