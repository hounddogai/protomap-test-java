package com.acme.finance.fpna.planversion.proposal;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPlanVersionDigestCodeLengthRule(int maxLength) implements PrimaryPlanVersionDigestRule {
    @Override
    public List<String> check(PrimaryPlanVersionDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
