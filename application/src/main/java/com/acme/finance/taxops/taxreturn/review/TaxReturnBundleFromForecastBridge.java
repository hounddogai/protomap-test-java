package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.taxops.taxreturn.returnpolicy.LenientTaxReturnLedgerPolicies;
import com.acme.finance.taxops.taxreturn.returnpolicy.WeightedTaxReturnForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnBundleFromForecastBridge {
    private TaxReturnBundleFromForecastBridge() {}

    public static Map<String, Double> summarizeWeightedTaxReturnForecastsForBundle(List<WeightedTaxReturnForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedTaxReturnForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnBundle> deriveTaxReturnBundlesFromForecast(List<WeightedTaxReturnForecast> items) {
        List<TaxReturnBundle> out = new ArrayList<>();
        for (WeightedTaxReturnForecast item : items) {
            TaxReturnBundle derived = TaxReturnBundles.newTaxReturnBundle(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeTaxReturnBundle(TaxReturnBundle item) {
        return LenientTaxReturnLedgerPolicies.normalizeLenientTaxReturnLedgerCode(item.getCode());
    }
}
