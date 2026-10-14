package com.acme.finance.taxops.withholding.adjustment;

import com.acme.finance.taxops.withholding.ledger.WithholdingEntry;
import com.acme.finance.taxops.withholding.ledger.WithholdingEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictWithholdingAdjustmentFromEntryBridge {
    private StrictWithholdingAdjustmentFromEntryBridge() {}

    public static Map<String, Double> summarizeWithholdingEntriesForAdjustment(List<WithholdingEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<StrictWithholdingAdjustment> deriveStrictWithholdingAdjustmentsFromEntry(List<WithholdingEntry> items) {
        List<StrictWithholdingAdjustment> out = new ArrayList<>();
        for (WithholdingEntry item : items) {
            StrictWithholdingAdjustment derived = StrictWithholdingAdjustments.newStrictWithholdingAdjustment(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateStrictWithholdingAdjustment(StrictWithholdingAdjustment item) {
        return WithholdingEntryPolicies.normalizeWithholdingEntryCode(item.getCode());
    }
}
