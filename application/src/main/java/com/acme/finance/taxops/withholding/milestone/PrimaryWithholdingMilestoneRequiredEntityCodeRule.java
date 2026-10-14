package com.acme.finance.taxops.withholding.milestone;

import java.util.ArrayList;
import java.util.List;

public record PrimaryWithholdingMilestoneRequiredEntityCodeRule(
        String message) implements PrimaryWithholdingMilestoneRule {
    @Override
    public List<String> check(PrimaryWithholdingMilestone item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
