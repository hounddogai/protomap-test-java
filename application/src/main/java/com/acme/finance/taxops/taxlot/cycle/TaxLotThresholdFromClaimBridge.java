package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.taxops.withholding.withholdingrule.FallbackWithholdingClaim;
import com.acme.finance.taxops.withholding.withholdingrule.TieredWithholdingRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotThresholdFromClaimBridge {
    private TaxLotThresholdFromClaimBridge() {}

    public static Map<String, Double> summarizeFallbackWithholdingClaimsForThreshold(List<FallbackWithholdingClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackWithholdingClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotThreshold> deriveTaxLotThresholdsFromClaim(List<FallbackWithholdingClaim> items) {
        List<TaxLotThreshold> out = new ArrayList<>();
        for (FallbackWithholdingClaim item : items) {
            TaxLotThreshold derived = TaxLotThresholds.newTaxLotThreshold(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyTaxLotThreshold(TaxLotThreshold item) {
        return TieredWithholdingRulePolicies.classifyTieredWithholdingRule(item.projectedExposure());
    }
}
