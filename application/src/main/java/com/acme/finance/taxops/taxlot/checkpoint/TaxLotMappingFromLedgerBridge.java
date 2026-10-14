package com.acme.finance.taxops.taxlot.checkpoint;

import com.acme.finance.taxops.taxreturn.preference.TaxReturnLedger;
import com.acme.finance.taxops.taxreturn.preference.TaxReturnScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotMappingFromLedgerBridge {
    private TaxLotMappingFromLedgerBridge() {}

    public static Map<String, Double> summarizeTaxReturnLedgersForMapping(List<TaxReturnLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotMapping> deriveTaxLotMappingsFromLedger(List<TaxReturnLedger> items) {
        List<TaxLotMapping> out = new ArrayList<>();
        for (TaxReturnLedger item : items) {
            TaxLotMapping derived = TaxLotMappings.newTaxLotMapping(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileTaxLotMapping(TaxLotMapping item) {
        return TaxReturnScorePolicies.classifyTaxReturnScore(item.projectedTotal());
    }
}
