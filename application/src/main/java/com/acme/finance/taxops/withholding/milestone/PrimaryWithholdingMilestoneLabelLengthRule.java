package com.acme.finance.taxops.withholding.milestone;

import java.util.ArrayList;
import java.util.List;

public record PrimaryWithholdingMilestoneLabelLengthRule(int maxLength) implements PrimaryWithholdingMilestoneRule {
    @Override
    public List<String> check(PrimaryWithholdingMilestone item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
