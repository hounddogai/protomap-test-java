package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public record CappedAttestationNoticeChecksumLengthRule(int maxLength) implements CappedAttestationNoticeRule {
    @Override
    public List<String> check(CappedAttestationNotice item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
