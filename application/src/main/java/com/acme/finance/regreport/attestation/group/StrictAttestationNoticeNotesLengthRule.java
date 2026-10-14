package com.acme.finance.regreport.attestation.group;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationNoticeNotesLengthRule(int maxLength) implements StrictAttestationNoticeRule {
    @Override
    public List<String> check(StrictAttestationNotice item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
