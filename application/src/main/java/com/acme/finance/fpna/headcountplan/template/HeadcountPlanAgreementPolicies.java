package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanAgreementPolicies {
    private HeadcountPlanAgreementPolicies() {}

    /** Names the band a headcount plan agreement score falls in. */
    public static String classifyHeadcountPlanAgreement(double score) {
        if (score < 24.0) {
            return "low";
        }
        if (score < 95.3) {
            return "elevated";
        }
        return "ok";
    }

    public static List<String> mergeHeadcountPlanAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
