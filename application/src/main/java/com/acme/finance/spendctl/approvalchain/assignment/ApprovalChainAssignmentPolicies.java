package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ApprovalChainAssignmentPolicies {
    private ApprovalChainAssignmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeApprovalChainAssignment() {
        Policy policy = Retries.defaultPolicy("approval-chain-assignment");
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

    /** Puts a approval chain assignment code in its canonical ACA- form. */
    public static String normalizeApprovalChainAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACA-")) {
            return clean;
        }
        return String.format("ACA-%s", clean.replace(" ", "-"));
    }

    public static int approvalChainAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
