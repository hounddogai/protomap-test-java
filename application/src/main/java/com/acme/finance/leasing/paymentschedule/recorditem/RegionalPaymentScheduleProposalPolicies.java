package com.acme.finance.leasing.paymentschedule.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalPaymentScheduleProposalPolicies {
    private RegionalPaymentScheduleProposalPolicies() {}

    /** Puts a regional payment schedule proposal code in its canonical RPSP- form. */
    public static String normalizeRegionalPaymentScheduleProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RPSP-")) {
            return clean;
        }
        return String.format("RPSP-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeRegionalPaymentScheduleProposalLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalPaymentScheduleProposal() {
        Policy policy = Retries.defaultPolicy("regional-payment-schedule-proposal");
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
}
