package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.taxops.withholding.schedule.PendingWithholdingBaselinePolicies;
import com.acme.finance.taxops.withholding.schedule.WeightedWithholdingBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnCheckpointFromBundleBridge {
    private TaxReturnCheckpointFromBundleBridge() {}

    public static Map<String, Double> summarizeWeightedWithholdingBundlesForCheckpoint(List<WeightedWithholdingBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedWithholdingBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnCheckpoint> deriveTaxReturnCheckpointsFromBundle(List<WeightedWithholdingBundle> items) {
        List<TaxReturnCheckpoint> out = new ArrayList<>();
        for (WeightedWithholdingBundle item : items) {
            TaxReturnCheckpoint derived = TaxReturnCheckpoints.newTaxReturnCheckpoint(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateTaxReturnCheckpoint(TaxReturnCheckpoint item) {
        return PendingWithholdingBaselinePolicies.normalizePendingWithholdingBaselineCode(item.getCode());
    }
}
