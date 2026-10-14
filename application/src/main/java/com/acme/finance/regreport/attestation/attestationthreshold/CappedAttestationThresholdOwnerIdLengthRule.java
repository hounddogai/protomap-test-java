package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;

public record CappedAttestationThresholdOwnerIdLengthRule(int maxLength) implements CappedAttestationThresholdRule {
    @Override
    public List<String> check(CappedAttestationThreshold item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
