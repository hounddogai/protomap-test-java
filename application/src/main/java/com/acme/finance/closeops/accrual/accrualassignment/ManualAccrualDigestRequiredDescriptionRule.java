package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;
import java.util.List;

public record ManualAccrualDigestRequiredDescriptionRule(String message) implements ManualAccrualDigestRule {
    @Override
    public List<String> check(ManualAccrualDigest item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
