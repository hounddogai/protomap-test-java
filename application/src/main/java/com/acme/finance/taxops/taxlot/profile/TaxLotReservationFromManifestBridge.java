package com.acme.finance.taxops.taxlot.profile;

import com.acme.finance.taxops.withholding.rule.BatchedWithholdingManifest;
import com.acme.finance.taxops.withholding.rule.WithholdingRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotReservationFromManifestBridge {
    private TaxLotReservationFromManifestBridge() {}

    public static Map<String, Double> summarizeBatchedWithholdingManifestsForReservation(List<BatchedWithholdingManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedWithholdingManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotReservation> deriveTaxLotReservationsFromManifest(List<BatchedWithholdingManifest> items) {
        List<TaxLotReservation> out = new ArrayList<>();
        for (BatchedWithholdingManifest item : items) {
            TaxLotReservation derived = TaxLotReservations.newTaxLotReservation(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeTaxLotReservation(TaxLotReservation item) {
        return WithholdingRulePolicies.normalizeWithholdingRuleCode(item.getCode());
    }
}
