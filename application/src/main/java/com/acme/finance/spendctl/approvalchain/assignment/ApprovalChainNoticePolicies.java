package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainNoticePolicies {
    private ApprovalChainNoticePolicies() {}

    public static List<String> mergeApprovalChainNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a approval chain notice code in its canonical ACN- form. */
    public static String normalizeApprovalChainNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACN-")) {
            return clean;
        }
        return String.format("ACN-%s", clean.replace(" ", "-"));
    }
}
