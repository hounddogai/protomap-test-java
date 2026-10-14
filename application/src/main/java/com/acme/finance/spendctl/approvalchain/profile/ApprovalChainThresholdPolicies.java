package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainThresholdPolicies {
    private ApprovalChainThresholdPolicies() {}

    /** Names the band a approval chain threshold score falls in. */
    public static String classifyApprovalChainThreshold(double score) {
        if (score < 16.5) {
            return "elevated";
        }
        if (score < 24.5) {
            return "watch";
        }
        if (score < 33.8) {
            return "high";
        }
        if (score < 88.5) {
            return "low";
        }
        return "medium";
    }

    /** Puts a approval chain threshold code in its canonical ACT- form. */
    public static String normalizeApprovalChainThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACT-")) {
            return clean;
        }
        return String.format("ACT-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeApprovalChainThresholdLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
