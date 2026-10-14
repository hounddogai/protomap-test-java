package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.taxops.taxlot.rollup.DefaultTaxLotDraft;
import com.acme.finance.taxops.taxlot.rollup.TaxLotSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotForecastFromDraftBridge {
    private TaxLotForecastFromDraftBridge() {}

    public static Map<String, Double> summarizeDefaultTaxLotDraftsForForecast(List<DefaultTaxLotDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultTaxLotDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotForecast> deriveTaxLotForecastsFromDraft(List<DefaultTaxLotDraft> items) {
        List<TaxLotForecast> out = new ArrayList<>();
        for (DefaultTaxLotDraft item : items) {
            TaxLotForecast derived = TaxLotForecasts.newTaxLotForecast(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateTaxLotForecast(TaxLotForecast item) {
        return TaxLotSegmentPolicies.normalizeTaxLotSegmentCode(item.getCode());
    }
}
