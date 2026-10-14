package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledApprovalChainProfilePolicies {
    private ScheduledApprovalChainProfilePolicies() {}

    /** Puts a scheduled approval chain profile code in its canonical SACP- form. */
    public static String normalizeScheduledApprovalChainProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SACP-")) {
            return clean;
        }
        return String.format("SACP-%s", clean.replace(" ", "-"));
    }

    public static double scheduledApprovalChainProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.32;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledApprovalChainProfile() {
        Policy policy = Retries.defaultPolicy("scheduled-approval-chain-profile");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergeScheduledApprovalChainProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
