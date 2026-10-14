package com.acme.finance.taxops.withholding.ledger;

import com.acme.finance.taxops.withholding.template.FallbackWithholdingDigest;
import com.acme.finance.taxops.withholding.template.FallbackWithholdingSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingEntryFromDigestBridge {
    private WithholdingEntryFromDigestBridge() {}

    public static Map<String, Double> summarizeFallbackWithholdingDigestsForEntry(List<FallbackWithholdingDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackWithholdingDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingEntry> deriveWithholdingEntriesFromDigest(List<FallbackWithholdingDigest> items) {
        List<WithholdingEntry> out = new ArrayList<>();
        for (FallbackWithholdingDigest item : items) {
            WithholdingEntry derived = WithholdingEntries.newWithholdingEntry(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateWithholdingEntry(WithholdingEntry item) {
        return FallbackWithholdingSlotPolicies.fallbackWithholdingSlotBucket(item.effectiveLoad());
    }
}
