package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class GlobalApprovalChainNoticePolicies {
    private GlobalApprovalChainNoticePolicies() {}

    /** Puts a global approval chain notice code in its canonical GACN- form. */
    public static String normalizeGlobalApprovalChainNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GACN-")) {
            return clean;
        }
        return String.format("GACN-%s", clean.replace(" ", "-"));
    }

    public static int globalApprovalChainNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalApprovalChainNotice() {
        Policy policy = Retries.defaultPolicy("global-approval-chain-notice");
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
}
