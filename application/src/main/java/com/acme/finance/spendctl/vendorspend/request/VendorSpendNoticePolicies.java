package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendNoticePolicies {
    private VendorSpendNoticePolicies() {}

    public static List<String> mergeVendorSpendNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVendorSpendNotice() {
        Policy policy = Retries.defaultPolicy("vendor-spend-notice");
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

    /** Names the band a vendor spend notice score falls in. */
    public static String classifyVendorSpendNotice(double score) {
        if (score < 38.3) {
            return "ok";
        }
        if (score < 66.0) {
            return "low";
        }
        if (score < 77.4) {
            return "elevated";
        }
        if (score < 84.4) {
            return "critical";
        }
        return "watch";
    }

    public static double vendorSpendNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
