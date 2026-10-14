package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AttestationOverridePolicies {
    private AttestationOverridePolicies() {}

    /** Names the band a attestation override score falls in. */
    public static String classifyAttestationOverride(double score) {
        if (score < 52.8) {
            return "high";
        }
        if (score < 61.3) {
            return "critical";
        }
        return "ok";
    }

    public static List<String> mergeAttestationOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String attestationOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
