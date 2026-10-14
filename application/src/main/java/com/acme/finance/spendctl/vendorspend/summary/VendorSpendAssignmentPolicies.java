package com.acme.finance.spendctl.vendorspend.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendAssignmentPolicies {
    private VendorSpendAssignmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVendorSpendAssignment() {
        Policy policy = Retries.defaultPolicy("vendor-spend-assignment");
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

    /** Names the band a vendor spend assignment score falls in. */
    public static String classifyVendorSpendAssignment(double score) {
        if (score < 29.8) {
            return "ok";
        }
        if (score < 97.6) {
            return "medium";
        }
        if (score < 97.6) {
            return "critical";
        }
        return "low";
    }

    public static List<String> mergeVendorSpendAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
