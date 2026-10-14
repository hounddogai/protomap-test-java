package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.taxops.taxreturn.summary.TaxReturnBaselinePolicies;
import com.acme.finance.taxops.taxreturn.summary.TaxReturnSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultTaxLotDraftFromSummaryBridge {
    private DefaultTaxLotDraftFromSummaryBridge() {}

    public static Map<String, Double> summarizeTaxReturnSummariesForDraft(List<TaxReturnSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultTaxLotDraft> deriveDefaultTaxLotDraftsFromSummary(List<TaxReturnSummary> items) {
        List<DefaultTaxLotDraft> out = new ArrayList<>();
        for (TaxReturnSummary item : items) {
            DefaultTaxLotDraft derived = DefaultTaxLotDrafts.newDefaultTaxLotDraft(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateDefaultTaxLotDraft(DefaultTaxLotDraft item) {
        return TaxReturnBaselinePolicies.classifyTaxReturnBaseline(item.measuredValue());
    }
}
