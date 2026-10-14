package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.taxops.taxreturn.preference.TaxReturnScore;
import com.acme.finance.taxops.taxreturn.preference.TaxReturnScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingCheckpointFromScoreBridge {
    private WithholdingCheckpointFromScoreBridge() {}

    public static Map<String, Double> summarizeTaxReturnScoresForCheckpoint(List<TaxReturnScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingCheckpoint> deriveWithholdingCheckpointsFromScore(List<TaxReturnScore> items) {
        List<WithholdingCheckpoint> out = new ArrayList<>();
        for (TaxReturnScore item : items) {
            WithholdingCheckpoint derived = WithholdingCheckpoints.newWithholdingCheckpoint(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchWithholdingCheckpoint(WithholdingCheckpoint item) {
        return TaxReturnScorePolicies.classifyTaxReturnScore(item.weightedValue());
    }
}
