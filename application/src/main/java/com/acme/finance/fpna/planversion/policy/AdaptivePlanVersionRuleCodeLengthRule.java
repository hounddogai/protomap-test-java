package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePlanVersionRuleCodeLengthRule(int maxLength) implements AdaptivePlanVersionRuleRule {
    @Override
    public List<String> check(AdaptivePlanVersionRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
