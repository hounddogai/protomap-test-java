package com.acme.finance.revrec.deferral.allocation;

import java.util.ArrayList;
import java.util.List;

public record DeferralBatchNameLengthRule(int maxLength) implements DeferralBatchRule {
    @Override
    public List<String> check(DeferralBatch item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
