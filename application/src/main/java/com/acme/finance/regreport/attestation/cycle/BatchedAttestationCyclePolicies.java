package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedAttestationCyclePolicies {
    private BatchedAttestationCyclePolicies() {}

    /** Names the band a batched attestation cycle score falls in. */
    public static String classifyBatchedAttestationCycle(double score) {
        if (score < 13.0) {
            return "high";
        }
        if (score < 21.0) {
            return "low";
        }
        if (score < 53.4) {
            return "watch";
        }
        return "elevated";
    }

    public static List<String> mergeBatchedAttestationCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
