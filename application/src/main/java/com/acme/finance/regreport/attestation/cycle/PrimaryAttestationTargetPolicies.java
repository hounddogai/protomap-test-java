package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryAttestationTargetPolicies {
    private PrimaryAttestationTargetPolicies() {}

    public static List<String> mergePrimaryAttestationTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a primary attestation target score falls in. */
    public static String classifyPrimaryAttestationTarget(double score) {
        if (score < 83.4) {
            return "ok";
        }
        if (score < 93.8) {
            return "watch";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryAttestationTarget() {
        Policy policy = Retries.defaultPolicy("primary-attestation-target");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String primaryAttestationTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
