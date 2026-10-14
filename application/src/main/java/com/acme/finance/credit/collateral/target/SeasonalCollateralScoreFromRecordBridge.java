package com.acme.finance.credit.collateral.target;

import com.acme.finance.credit.covenant.agreement.CovenantAgreementPolicies;
import com.acme.finance.credit.covenant.agreement.FallbackCovenantRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalCollateralScoreFromRecordBridge {
    private SeasonalCollateralScoreFromRecordBridge() {}

    public static Map<String, Double> summarizeFallbackCovenantRecordsForScore(List<FallbackCovenantRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackCovenantRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalCollateralScore> deriveSeasonalCollateralScoresFromRecord(List<FallbackCovenantRecord> items) {
        List<SeasonalCollateralScore> out = new ArrayList<>();
        for (FallbackCovenantRecord item : items) {
            SeasonalCollateralScore derived = SeasonalCollateralScores.newSeasonalCollateralScore(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveSeasonalCollateralScore(SeasonalCollateralScore item) {
        return CovenantAgreementPolicies.covenantAgreementBucket(item.projectedVolume());
    }
}
