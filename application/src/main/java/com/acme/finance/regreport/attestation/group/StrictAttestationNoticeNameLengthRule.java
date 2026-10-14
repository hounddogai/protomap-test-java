package com.acme.finance.regreport.attestation.group;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationNoticeNameLengthRule(int maxLength) implements StrictAttestationNoticeRule {
    @Override
    public List<String> check(StrictAttestationNotice item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
