package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PendingHeadcountPlanLedgerPolicies {
    private PendingHeadcountPlanLedgerPolicies() {}

    /** Puts a pending headcount plan ledger code in its canonical PHPL- form. */
    public static String normalizePendingHeadcountPlanLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PHPL-")) {
            return clean;
        }
        return String.format("PHPL-%s", clean.replace(" ", "-"));
    }

    public static String pendingHeadcountPlanLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingHeadcountPlanLedger() {
        Policy policy = Retries.defaultPolicy("pending-headcount-plan-ledger");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
