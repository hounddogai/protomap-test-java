package com.acme.finance.regreport.attestation.group;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationNoticeCodeLengthRule(int maxLength) implements StrictAttestationNoticeRule {
    @Override
    public List<String> check(StrictAttestationNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
