package com.acme.finance.spendctl.approvalchain.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainWindowPolicies {
    private ApprovalChainWindowPolicies() {}

    public static List<String> mergeApprovalChainWindowLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a approval chain window code in its canonical ACW- form. */
    public static String normalizeApprovalChainWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACW-")) {
            return clean;
        }
        return String.format("ACW-%s", clean.replace(" ", "-"));
    }
}
