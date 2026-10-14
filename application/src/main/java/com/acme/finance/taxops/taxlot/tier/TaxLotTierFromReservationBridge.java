package com.acme.finance.taxops.taxlot.tier;

import com.acme.finance.taxops.taxreturn.template.TaxReturnReservation;
import com.acme.finance.taxops.taxreturn.template.TaxReturnTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotTierFromReservationBridge {
    private TaxLotTierFromReservationBridge() {}

    public static Map<String, Double> summarizeTaxReturnReservationsForTier(List<TaxReturnReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotTier> deriveTaxLotTiersFromReservation(List<TaxReturnReservation> items) {
        List<TaxLotTier> out = new ArrayList<>();
        for (TaxReturnReservation item : items) {
            TaxLotTier derived = TaxLotTiers.newTaxLotTier(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeTaxLotTier(TaxLotTier item) {
        return TaxReturnTemplatePolicies.taxReturnTemplateWeight(1, true);
    }
}
