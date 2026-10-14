package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainDraftPolicies {
    private ApprovalChainDraftPolicies() {}

    public static String approvalChainDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a approval chain draft code in its canonical ACD- form. */
    public static String normalizeApprovalChainDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACD-")) {
            return clean;
        }
        return String.format("ACD-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeApprovalChainDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a approval chain draft score falls in. */
    public static String classifyApprovalChainDraft(double score) {
        if (score < 2.2) {
            return "ok";
        }
        if (score < 14.0) {
            return "watch";
        }
        if (score < 29.2) {
            return "low";
        }
        return "high";
    }
}
