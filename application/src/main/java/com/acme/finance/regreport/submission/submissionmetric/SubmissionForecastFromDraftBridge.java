package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.regreport.statutoryreturn.draft.StatutoryReturnDraft;
import com.acme.finance.regreport.statutoryreturn.draft.StatutoryReturnScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionForecastFromDraftBridge {
    private SubmissionForecastFromDraftBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnDraftsForForecast(List<StatutoryReturnDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionForecast> deriveSubmissionForecastsFromDraft(List<StatutoryReturnDraft> items) {
        List<SubmissionForecast> out = new ArrayList<>();
        for (StatutoryReturnDraft item : items) {
            SubmissionForecast derived = SubmissionForecasts.newSubmissionForecast(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double settleSubmissionForecast(SubmissionForecast item) {
        return StatutoryReturnScorePolicies.statutoryReturnScoreWeight(9, true);
    }
}
