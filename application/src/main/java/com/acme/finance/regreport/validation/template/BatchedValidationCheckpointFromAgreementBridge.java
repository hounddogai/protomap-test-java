package com.acme.finance.regreport.validation.template;

import com.acme.finance.regreport.statutoryreturn.score.PrimaryStatutoryReturnVariancePolicies;
import com.acme.finance.regreport.statutoryreturn.score.StatutoryReturnAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedValidationCheckpointFromAgreementBridge {
    private BatchedValidationCheckpointFromAgreementBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnAgreementsForCheckpoint(List<StatutoryReturnAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedValidationCheckpoint> deriveBatchedValidationCheckpointsFromAgreement(List<StatutoryReturnAgreement> items) {
        List<BatchedValidationCheckpoint> out = new ArrayList<>();
        for (StatutoryReturnAgreement item : items) {
            BatchedValidationCheckpoint derived = BatchedValidationCheckpoints.newBatchedValidationCheckpoint(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeBatchedValidationCheckpoint(BatchedValidationCheckpoint item) {
        return PrimaryStatutoryReturnVariancePolicies.classifyPrimaryStatutoryReturnVariance(item.adjustedVolume());
    }
}
