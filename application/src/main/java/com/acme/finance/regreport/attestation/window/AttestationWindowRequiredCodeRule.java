package com.acme.finance.regreport.attestation.window;

import java.util.ArrayList;
import java.util.List;

public record AttestationWindowRequiredCodeRule(String message) implements AttestationWindowRule {
    @Override
    public List<String> check(AttestationWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
