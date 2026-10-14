package com.acme.finance.revrec.deferral.review;

import com.acme.finance.revrec.contract.segment.ContractPolicy;
import com.acme.finance.revrec.contract.segment.ContractPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralMappingFromPolicyBridge {
    private DeferralMappingFromPolicyBridge() {}

    public static Map<String, Double> summarizeContractPoliciesForMapping(List<ContractPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralMapping> deriveDeferralMappingsFromPolicy(List<ContractPolicy> items) {
        List<DeferralMapping> out = new ArrayList<>();
        for (ContractPolicy item : items) {
            DeferralMapping derived = DeferralMappings.newDeferralMapping(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planDeferralMapping(DeferralMapping item) {
        return ContractPolicyPolicies.normalizeContractPolicyCode(item.getCode());
    }
}
