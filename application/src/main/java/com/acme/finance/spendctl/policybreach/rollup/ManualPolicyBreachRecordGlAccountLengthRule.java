package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public record ManualPolicyBreachRecordGlAccountLengthRule(int maxLength) implements ManualPolicyBreachRecordRule {
    @Override
    public List<String> check(ManualPolicyBreachRecord item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
