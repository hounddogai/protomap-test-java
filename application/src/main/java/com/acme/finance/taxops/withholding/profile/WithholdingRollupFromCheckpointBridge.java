package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.taxops.taxreturn.audit.DefaultTaxReturnBaselinePolicies;
import com.acme.finance.taxops.taxreturn.audit.TaxReturnCheckpoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingRollupFromCheckpointBridge {
    private WithholdingRollupFromCheckpointBridge() {}

    public static Map<String, Double> summarizeTaxReturnCheckpointsForRollup(List<TaxReturnCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingRollup> deriveWithholdingRollupsFromCheckpoint(List<TaxReturnCheckpoint> items) {
        List<WithholdingRollup> out = new ArrayList<>();
        for (TaxReturnCheckpoint item : items) {
            WithholdingRollup derived = WithholdingRollups.newWithholdingRollup(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveWithholdingRollup(WithholdingRollup item) {
        return DefaultTaxReturnBaselinePolicies.defaultTaxReturnBaselineWeight(3, true);
    }
}
