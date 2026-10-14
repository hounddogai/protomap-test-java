package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCommitmentScheduleExternalRefLengthRule(int maxLength) implements PrimaryCommitmentScheduleRule {
    @Override
    public List<String> check(PrimaryCommitmentSchedule item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
