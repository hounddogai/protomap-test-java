package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public record RegionalAttestationNoticeCodeLengthRule(int maxLength) implements RegionalAttestationNoticeRule {
    @Override
    public List<String> check(RegionalAttestationNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
