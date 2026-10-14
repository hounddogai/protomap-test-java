package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCommitmentScheduleCodeLengthRule(int maxLength) implements PrimaryCommitmentScheduleRule {
    @Override
    public List<String> check(PrimaryCommitmentSchedule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
