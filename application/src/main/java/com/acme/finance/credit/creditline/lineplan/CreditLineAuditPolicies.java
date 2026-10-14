package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CreditLineAuditPolicies {
    private CreditLineAuditPolicies() {}

    /** Names the band a credit line audit score falls in. */
    public static String classifyCreditLineAudit(double score) {
        if (score < 57.9) {
            return "watch";
        }
        if (score < 92.0) {
            return "low";
        }
        if (score < 96.0) {
            return "minimal";
        }
        return "ok";
    }

    public static List<String> mergeCreditLineAuditLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
