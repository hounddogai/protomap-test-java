package com.acme.finance.revrec.deferral.deferralestimate;

import java.util.ArrayList;
import java.util.List;

public record DeferralAssignmentCodeLengthRule(int maxLength) implements DeferralAssignmentRule {
    @Override
    public List<String> check(DeferralAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
