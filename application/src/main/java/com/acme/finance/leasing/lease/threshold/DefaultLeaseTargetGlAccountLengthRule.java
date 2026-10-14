package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public record DefaultLeaseTargetGlAccountLengthRule(int maxLength) implements DefaultLeaseTargetRule {
    @Override
    public List<String> check(DefaultLeaseTarget item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
