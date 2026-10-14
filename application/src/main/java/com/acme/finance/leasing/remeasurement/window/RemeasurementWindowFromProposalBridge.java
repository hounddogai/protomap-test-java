package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.leasing.amortization.snapshot.AmortizationProposal;
import com.acme.finance.leasing.amortization.snapshot.AmortizationSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementWindowFromProposalBridge {
    private RemeasurementWindowFromProposalBridge() {}

    public static Map<String, Double> summarizeAmortizationProposalsForWindow(List<AmortizationProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementWindow> deriveRemeasurementWindowsFromProposal(List<AmortizationProposal> items) {
        List<RemeasurementWindow> out = new ArrayList<>();
        for (AmortizationProposal item : items) {
            RemeasurementWindow derived = RemeasurementWindows.newRemeasurementWindow(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateRemeasurementWindow(RemeasurementWindow item) {
        return AmortizationSnapshotPolicies.amortizationSnapshotBucket(item.effectiveExposure());
    }
}
