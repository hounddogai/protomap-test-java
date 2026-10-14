package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictStatutoryReturnLedgerPolicies {
    private StrictStatutoryReturnLedgerPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictStatutoryReturnLedger() {
        Policy policy = Retries.defaultPolicy("strict-statutory-return-ledger");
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

    public static List<String> mergeStrictStatutoryReturnLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a strict statutory return ledger score falls in. */
    public static String classifyStrictStatutoryReturnLedger(double score) {
        if (score < 11.6) {
            return "watch";
        }
        if (score < 74.7) {
            return "elevated";
        }
        return "critical";
    }
}
