package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.leasing.amortization.amortizationdraft.LegacyAmortizationRecordPolicies;
import com.acme.finance.leasing.amortization.amortizationdraft.ManualAmortizationDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledRenewalAssignmentFromDigestBridge {
    private ScheduledRenewalAssignmentFromDigestBridge() {}

    public static Map<String, Double> summarizeManualAmortizationDigestsForAssignment(List<ManualAmortizationDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualAmortizationDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledRenewalAssignment> deriveScheduledRenewalAssignmentsFromDigest(List<ManualAmortizationDigest> items) {
        List<ScheduledRenewalAssignment> out = new ArrayList<>();
        for (ManualAmortizationDigest item : items) {
            ScheduledRenewalAssignment derived = ScheduledRenewalAssignments.newScheduledRenewalAssignment(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankScheduledRenewalAssignment(ScheduledRenewalAssignment item) {
        return LegacyAmortizationRecordPolicies.normalizeLegacyAmortizationRecordCode(item.getCode());
    }
}
