package com.acme.finance.taxops.withholding.ledger;

import com.acme.finance.taxops.taxreturn.draft.BatchedTaxReturnGroup;
import com.acme.finance.taxops.taxreturn.draft.LenientTaxReturnDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingEntryFromGroupBridge {
    private WithholdingEntryFromGroupBridge() {}

    public static Map<String, Double> summarizeBatchedTaxReturnGroupsForEntry(List<BatchedTaxReturnGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedTaxReturnGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingEntry> deriveWithholdingEntriesFromGroup(List<BatchedTaxReturnGroup> items) {
        List<WithholdingEntry> out = new ArrayList<>();
        for (BatchedTaxReturnGroup item : items) {
            WithholdingEntry derived = WithholdingEntries.newWithholdingEntry(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveWithholdingEntry(WithholdingEntry item) {
        return LenientTaxReturnDraftPolicies.normalizeLenientTaxReturnDraftCode(item.getCode());
    }
}
