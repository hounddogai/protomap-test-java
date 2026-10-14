package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AttestationQuotaCodePrefixRule(String prefix) implements AttestationQuotaRule {
    @Override
    public List<String> check(AttestationQuota item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
