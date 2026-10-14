package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.investor.allocation.profile.AllocationProfile;
import com.acme.finance.investor.allocation.profile.AllocationProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualCapitalCallAgreementFromProfileBridge {
    private ManualCapitalCallAgreementFromProfileBridge() {}

    public static Map<String, Double> summarizeAllocationProfilesForAgreement(List<AllocationProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ManualCapitalCallAgreement> deriveManualCapitalCallAgreementsFromProfile(List<AllocationProfile> items) {
        List<ManualCapitalCallAgreement> out = new ArrayList<>();
        for (AllocationProfile item : items) {
            ManualCapitalCallAgreement derived = ManualCapitalCallAgreements.newManualCapitalCallAgreement(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double estimateManualCapitalCallAgreement(ManualCapitalCallAgreement item) {
        return AllocationProfilePolicies.allocationProfileWeight(9, true);
    }
}
