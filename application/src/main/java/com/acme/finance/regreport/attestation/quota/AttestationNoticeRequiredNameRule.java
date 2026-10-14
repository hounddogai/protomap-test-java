package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public record AttestationNoticeRequiredNameRule(String message) implements AttestationNoticeRule {
    @Override
    public List<String> check(AttestationNotice item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
