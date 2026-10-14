package com.acme.finance.regreport.attestation.group;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationNoticeStartsAtRangeRule(int min, int max) implements StrictAttestationNoticeRule {
    @Override
    public List<String> check(StrictAttestationNotice item) {
        int value = item.getStartsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("starts at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("starts at %s is above %s", value, max));
        }
        return problems;
    }
}
