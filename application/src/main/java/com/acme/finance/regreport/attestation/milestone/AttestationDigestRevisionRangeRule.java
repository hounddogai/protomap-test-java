package com.acme.finance.regreport.attestation.milestone;

import java.util.ArrayList;
import java.util.List;

public record AttestationDigestRevisionRangeRule(int min, int max) implements AttestationDigestRule {
    @Override
    public List<String> check(AttestationDigest item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
