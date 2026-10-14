package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;

public record AttestationAdjustmentContactEmailLengthRule(int maxLength) implements AttestationAdjustmentRule {
    @Override
    public List<String> check(AttestationAdjustment item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
