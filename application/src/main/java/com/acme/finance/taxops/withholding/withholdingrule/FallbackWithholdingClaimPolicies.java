package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackWithholdingClaimPolicies {
    private FallbackWithholdingClaimPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackWithholdingClaim() {
        Policy policy = Retries.defaultPolicy("fallback-withholding-claim");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergeFallbackWithholdingClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
