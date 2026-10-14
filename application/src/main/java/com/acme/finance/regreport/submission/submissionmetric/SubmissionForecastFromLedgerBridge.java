package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.regreport.filing.ledger.FilingLedger;
import com.acme.finance.regreport.filing.ledger.RegionalFilingEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionForecastFromLedgerBridge {
    private SubmissionForecastFromLedgerBridge() {}

    public static Map<String, Double> summarizeFilingLedgersForForecast(List<FilingLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionForecast> deriveSubmissionForecastsFromLedger(List<FilingLedger> items) {
        List<SubmissionForecast> out = new ArrayList<>();
        for (FilingLedger item : items) {
            SubmissionForecast derived = SubmissionForecasts.newSubmissionForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computeSubmissionForecast(SubmissionForecast item) {
        return RegionalFilingEstimatePolicies.regionalFilingEstimateWeight(7, true);
    }
}
