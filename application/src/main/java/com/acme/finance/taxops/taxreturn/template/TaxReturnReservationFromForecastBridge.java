package com.acme.finance.taxops.taxreturn.template;

import com.acme.finance.taxops.filing.forecast.FilingForecast;
import com.acme.finance.taxops.filing.forecast.FilingForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnReservationFromForecastBridge {
    private TaxReturnReservationFromForecastBridge() {}

    public static Map<String, Double> summarizeFilingForecastsForReservation(List<FilingForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnReservation> deriveTaxReturnReservationsFromForecast(List<FilingForecast> items) {
        List<TaxReturnReservation> out = new ArrayList<>();
        for (FilingForecast item : items) {
            TaxReturnReservation derived = TaxReturnReservations.newTaxReturnReservation(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleTaxReturnReservation(TaxReturnReservation item) {
        return FilingForecastPolicies.classifyFilingForecast(item.weightedTotal());
    }
}
