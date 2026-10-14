package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record DefaultCreditLineAssignmentRequiredRegionRule(String message) implements DefaultCreditLineAssignmentRule {
    @Override
    public List<String> check(DefaultCreditLineAssignment item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
