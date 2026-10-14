package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.taxops.withholding.claim.ManualWithholdingDigest;
import com.acme.finance.taxops.withholding.claim.ManualWithholdingDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotBaselineFromDigestBridge {
    private TaxLotBaselineFromDigestBridge() {}

    public static Map<String, Double> summarizeManualWithholdingDigestsForBaseline(List<ManualWithholdingDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualWithholdingDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotBaseline> deriveTaxLotBaselinesFromDigest(List<ManualWithholdingDigest> items) {
        List<TaxLotBaseline> out = new ArrayList<>();
        for (ManualWithholdingDigest item : items) {
            TaxLotBaseline derived = TaxLotBaselines.newTaxLotBaseline(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double allocateTaxLotBaseline(TaxLotBaseline item) {
        return ManualWithholdingDigestPolicies.manualWithholdingDigestWeight(4, true);
    }
}
