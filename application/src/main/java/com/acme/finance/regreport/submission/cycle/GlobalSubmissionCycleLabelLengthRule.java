package com.acme.finance.regreport.submission.cycle;

import java.util.ArrayList;
import java.util.List;

public record GlobalSubmissionCycleLabelLengthRule(int maxLength) implements GlobalSubmissionCycleRule {
    @Override
    public List<String> check(GlobalSubmissionCycle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
