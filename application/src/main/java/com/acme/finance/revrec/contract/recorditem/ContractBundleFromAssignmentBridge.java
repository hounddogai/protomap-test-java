package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.revrec.contract.cycle.ContractAssignment;
import com.acme.finance.revrec.contract.cycle.ContractAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractBundleFromAssignmentBridge {
    private ContractBundleFromAssignmentBridge() {}

    public static Map<String, Double> summarizeContractAssignmentsForBundle(List<ContractAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ContractBundle> deriveContractBundlesFromAssignment(List<ContractAssignment> items) {
        List<ContractBundle> out = new ArrayList<>();
        for (ContractAssignment item : items) {
            ContractBundle derived = ContractBundles.newContractBundle(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double matchContractBundle(ContractBundle item) {
        return ContractAssignmentPolicies.contractAssignmentWeight(4, true);
    }
}
