package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record LegacyAttestationClaimBatchSizeRangeRule(int min, int max) implements LegacyAttestationClaimRule {
    @Override
    public List<String> check(LegacyAttestationClaim item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
