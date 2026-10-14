package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DefaultAttestationClaimPolicies {
    private DefaultAttestationClaimPolicies() {}

    /** Names the band a default attestation claim score falls in. */
    public static String classifyDefaultAttestationClaim(double score) {
        if (score < 25.7) {
            return "minimal";
        }
        if (score < 44.6) {
            return "elevated";
        }
        return "ok";
    }

    public static List<String> mergeDefaultAttestationClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
