package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultReconciliationAgreementPolicies {
    private DefaultReconciliationAgreementPolicies() {}

    /** Puts a default reconciliation agreement code in its canonical DRA- form. */
    public static String normalizeDefaultReconciliationAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DRA-")) {
            return clean;
        }
        return String.format("DRA-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeDefaultReconciliationAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
