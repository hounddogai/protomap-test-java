package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public record CappedAttestationNoticeEndsAtRangeRule(int min, int max) implements CappedAttestationNoticeRule {
    @Override
    public List<String> check(CappedAttestationNotice item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
