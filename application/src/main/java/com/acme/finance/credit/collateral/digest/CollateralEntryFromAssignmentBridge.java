package com.acme.finance.credit.collateral.digest;

import com.acme.finance.credit.collateral.assignment.CollateralAssignment;
import com.acme.finance.credit.collateral.assignment.CollateralManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CollateralEntryFromAssignmentBridge {
    private CollateralEntryFromAssignmentBridge() {}

    public static Map<String, Double> summarizeCollateralAssignmentsForEntry(List<CollateralAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CollateralEntry> deriveCollateralEntriesFromAssignment(List<CollateralAssignment> items) {
        List<CollateralEntry> out = new ArrayList<>();
        for (CollateralAssignment item : items) {
            CollateralEntry derived = CollateralEntries.newCollateralEntry(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveCollateralEntry(CollateralEntry item) {
        return CollateralManifestPolicies.classifyCollateralManifest(item.adjustedLoad());
    }
}
