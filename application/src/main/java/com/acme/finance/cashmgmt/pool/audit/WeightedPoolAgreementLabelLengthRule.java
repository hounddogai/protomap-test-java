package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public record WeightedPoolAgreementLabelLengthRule(int maxLength) implements WeightedPoolAgreementRule {
    @Override
    public List<String> check(WeightedPoolAgreement item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
