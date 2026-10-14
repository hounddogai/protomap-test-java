package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;

public record AttestationProfileCodeLengthRule(int maxLength) implements AttestationProfileRule {
    @Override
    public List<String> check(AttestationProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
