package com.acme.finance.investor.fund.fundsnapshot;

import com.acme.finance.investor.commitment.commitmenttarget.SeasonalCommitmentThreshold;
import com.acme.finance.investor.commitment.commitmenttarget.SeasonalCommitmentThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundAuditFromThresholdBridge {
    private FundAuditFromThresholdBridge() {}

    public static Map<String, Double> summarizeSeasonalCommitmentThresholdsForAudit(List<SeasonalCommitmentThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalCommitmentThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<FundAudit> deriveFundAuditsFromThreshold(List<SeasonalCommitmentThreshold> items) {
        List<FundAudit> out = new ArrayList<>();
        for (SeasonalCommitmentThreshold item : items) {
            FundAudit derived = FundAudits.newFundAudit(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveFundAudit(FundAudit item) {
        return SeasonalCommitmentThresholdPolicies.normalizeSeasonalCommitmentThresholdCode(item.getCode());
    }
}
