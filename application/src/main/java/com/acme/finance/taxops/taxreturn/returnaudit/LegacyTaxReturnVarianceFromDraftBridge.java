package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.taxops.taxlot.cycle.PendingTaxLotDraft;
import com.acme.finance.taxops.taxlot.cycle.TaxLotCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyTaxReturnVarianceFromDraftBridge {
    private LegacyTaxReturnVarianceFromDraftBridge() {}

    public static Map<String, Double> summarizePendingTaxLotDraftsForVariance(List<PendingTaxLotDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingTaxLotDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyTaxReturnVariance> deriveLegacyTaxReturnVariancesFromDraft(List<PendingTaxLotDraft> items) {
        List<LegacyTaxReturnVariance> out = new ArrayList<>();
        for (PendingTaxLotDraft item : items) {
            LegacyTaxReturnVariance derived = LegacyTaxReturnVariances.newLegacyTaxReturnVariance(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double applyLegacyTaxReturnVariance(LegacyTaxReturnVariance item) {
        return TaxLotCyclePolicies.taxLotCycleWeight(7, true);
    }
}
