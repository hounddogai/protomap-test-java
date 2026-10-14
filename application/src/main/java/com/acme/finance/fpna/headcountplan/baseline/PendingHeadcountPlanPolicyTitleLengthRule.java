package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public record PendingHeadcountPlanPolicyTitleLengthRule(int maxLength) implements PendingHeadcountPlanPolicyRule {
    @Override
    public List<String> check(PendingHeadcountPlanPolicy item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
