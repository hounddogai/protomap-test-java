package com.acme.finance.revrec.contract.variance;

import com.acme.finance.revrec.contract.agreement.BatchedContractAgreement;
import com.acme.finance.revrec.contract.agreement.ContractExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractCheckpointFromAgreementBridge {
    private ContractCheckpointFromAgreementBridge() {}

    public static Map<String, Double> summarizeBatchedContractAgreementsForCheckpoint(List<BatchedContractAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedContractAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ContractCheckpoint> deriveContractCheckpointsFromAgreement(List<BatchedContractAgreement> items) {
        List<ContractCheckpoint> out = new ArrayList<>();
        for (BatchedContractAgreement item : items) {
            ContractCheckpoint derived = ContractCheckpoints.newContractCheckpoint(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreContractCheckpoint(ContractCheckpoint item) {
        return ContractExceptionPolicies.contractExceptionBucket(item.projectedValue());
    }
}
