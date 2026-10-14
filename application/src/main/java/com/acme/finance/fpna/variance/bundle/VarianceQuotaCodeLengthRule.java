package com.acme.finance.fpna.variance.bundle;

import java.util.ArrayList;
import java.util.List;

public record VarianceQuotaCodeLengthRule(int maxLength) implements VarianceQuotaRule {
    @Override
    public List<String> check(VarianceQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
