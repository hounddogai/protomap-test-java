package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;

public record BatchedAttestationTargetNameLengthRule(int maxLength) implements BatchedAttestationTargetRule {
    @Override
    public List<String> check(BatchedAttestationTarget item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
