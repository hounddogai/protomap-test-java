package com.acme.finance.cashmgmt.forecast.threshold;

import com.acme.finance.cashmgmt.bankstatement.statementdraft.RollingBankStatementDraft;
import com.acme.finance.cashmgmt.bankstatement.statementdraft.RollingBankStatementDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastDigestFromDraftBridge {
    private ForecastDigestFromDraftBridge() {}

    public static Map<String, Double> summarizeRollingBankStatementDraftsForDigest(List<RollingBankStatementDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingBankStatementDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastDigest> deriveForecastDigestsFromDraft(List<RollingBankStatementDraft> items) {
        List<ForecastDigest> out = new ArrayList<>();
        for (RollingBankStatementDraft item : items) {
            ForecastDigest derived = ForecastDigests.newForecastDigest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchForecastDigest(ForecastDigest item) {
        return RollingBankStatementDraftPolicies.rollingBankStatementDraftBucket(item.adjustedValue());
    }
}
