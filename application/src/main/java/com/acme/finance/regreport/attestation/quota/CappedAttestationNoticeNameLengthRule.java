package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public record CappedAttestationNoticeNameLengthRule(int maxLength) implements CappedAttestationNoticeRule {
    @Override
    public List<String> check(CappedAttestationNotice item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
