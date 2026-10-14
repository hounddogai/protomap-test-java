package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;
import java.util.List;

public record ManualAccrualDigestRequiredNameRule(String message) implements ManualAccrualDigestRule {
    @Override
    public List<String> check(ManualAccrualDigest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
