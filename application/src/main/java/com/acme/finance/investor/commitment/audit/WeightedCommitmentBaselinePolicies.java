package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedCommitmentBaselinePolicies {
    private WeightedCommitmentBaselinePolicies() {}

    public static List<String> mergeWeightedCommitmentBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a weighted commitment baseline code in its canonical WCB- form. */
    public static String normalizeWeightedCommitmentBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WCB-")) {
            return clean;
        }
        return String.format("WCB-%s", clean.replace(" ", "-"));
    }
}
