package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;
import java.util.List;

public record ManualAccrualDigestCodeLengthRule(int maxLength) implements ManualAccrualDigestRule {
    @Override
    public List<String> check(ManualAccrualDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
