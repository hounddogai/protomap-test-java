package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryTaxReturnDigestPolicies {
    private PrimaryTaxReturnDigestPolicies() {}

    public static List<String> mergePrimaryTaxReturnDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryTaxReturnDigest() {
        Policy policy = Retries.defaultPolicy("primary-tax-return-digest");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a primary tax return digest score falls in. */
    public static String classifyPrimaryTaxReturnDigest(double score) {
        if (score < 9.0) {
            return "elevated";
        }
        if (score < 24.8) {
            return "medium";
        }
        if (score < 61.3) {
            return "low";
        }
        if (score < 88.6) {
            return "minimal";
        }
        return "watch";
    }
}
