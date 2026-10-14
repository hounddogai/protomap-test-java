package com.acme.finance.revrec.deferral.summary;

import com.acme.finance.revrec.contract.contractagreement.ContractMetricPolicies;
import com.acme.finance.revrec.contract.contractagreement.ContractPreference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralMilestoneFromPreferenceBridge {
    private DeferralMilestoneFromPreferenceBridge() {}

    public static Map<String, Double> summarizeContractPreferencesForMilestone(List<ContractPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralMilestone> deriveDeferralMilestonesFromPreference(List<ContractPreference> items) {
        List<DeferralMilestone> out = new ArrayList<>();
        for (ContractPreference item : items) {
            DeferralMilestone derived = DeferralMilestones.newDeferralMilestone(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveDeferralMilestone(DeferralMilestone item) {
        return ContractMetricPolicies.contractMetricWeight(9, true);
    }
}
