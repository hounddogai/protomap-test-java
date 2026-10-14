package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanPolicyCodeLengthRule(int maxLength) implements HeadcountPlanPolicyRule {
    @Override
    public List<String> check(HeadcountPlanPolicy item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
