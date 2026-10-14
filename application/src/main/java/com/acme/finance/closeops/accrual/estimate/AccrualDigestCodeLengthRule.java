package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;

public record AccrualDigestCodeLengthRule(int maxLength) implements AccrualDigestRule {
    @Override
    public List<String> check(AccrualDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
