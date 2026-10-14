package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.regreport.submission.submissionadjustment.SubmissionCheckpointPolicies;
import com.acme.finance.regreport.submission.submissionadjustment.SubmissionQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalStatutoryReturnLedgerFromQuotaBridge {
    private SeasonalStatutoryReturnLedgerFromQuotaBridge() {}

    public static Map<String, Double> summarizeSubmissionQuotasForLedger(List<SubmissionQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalStatutoryReturnLedger> deriveSeasonalStatutoryReturnLedgersFromQuota(List<SubmissionQuota> items) {
        List<SeasonalStatutoryReturnLedger> out = new ArrayList<>();
        for (SubmissionQuota item : items) {
            SeasonalStatutoryReturnLedger derived = SeasonalStatutoryReturnLedgers.newSeasonalStatutoryReturnLedger(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceSeasonalStatutoryReturnLedger(SeasonalStatutoryReturnLedger item) {
        return SubmissionCheckpointPolicies.normalizeSubmissionCheckpointCode(item.getCode());
    }
}
