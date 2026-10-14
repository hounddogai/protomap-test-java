package com.acme.finance.regreport.attestation.schedule;

import java.util.ArrayList;
import java.util.List;

public record AttestationScheduleLabelLengthRule(int maxLength) implements AttestationScheduleRule {
    @Override
    public List<String> check(AttestationSchedule item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
