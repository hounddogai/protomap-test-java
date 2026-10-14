package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public record AttestationQuotaRequiredContactEmailRule(String message) implements AttestationQuotaRule {
    @Override
    public List<String> check(AttestationQuota item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
