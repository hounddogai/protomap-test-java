package com.acme.finance.closeops.journal.journalforecast;

import com.acme.finance.closeops.consolidation.request.PrimaryConsolidationAgreement;
import com.acme.finance.closeops.consolidation.request.PrimaryConsolidationAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalJournalForecastFromAgreementBridge {
    private SeasonalJournalForecastFromAgreementBridge() {}

    public static Map<String, Double> summarizePrimaryConsolidationAgreementsForForecast(List<PrimaryConsolidationAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryConsolidationAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalJournalForecast> deriveSeasonalJournalForecastsFromAgreement(List<PrimaryConsolidationAgreement> items) {
        List<SeasonalJournalForecast> out = new ArrayList<>();
        for (PrimaryConsolidationAgreement item : items) {
            SeasonalJournalForecast derived = SeasonalJournalForecasts.newSeasonalJournalForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectSeasonalJournalForecast(SeasonalJournalForecast item) {
        return PrimaryConsolidationAgreementPolicies.normalizePrimaryConsolidationAgreementCode(item.getCode());
    }
}
