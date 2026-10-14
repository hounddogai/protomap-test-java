package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachClaimGlAccountLengthRule(int maxLength) implements PolicyBreachClaimRule {
    @Override
    public List<String> check(PolicyBreachClaim item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
