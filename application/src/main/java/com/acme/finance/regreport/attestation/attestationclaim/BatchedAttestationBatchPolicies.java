package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedAttestationBatchPolicies {
    private BatchedAttestationBatchPolicies() {}

    public static List<String> mergeBatchedAttestationBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double batchedAttestationBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.5;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a batched attestation batch score falls in. */
    public static String classifyBatchedAttestationBatch(double score) {
        if (score < 46.0) {
            return "medium";
        }
        if (score < 48.5) {
            return "critical";
        }
        if (score < 77.2) {
            return "high";
        }
        if (score < 96.6) {
            return "minimal";
        }
        return "low";
    }
}
