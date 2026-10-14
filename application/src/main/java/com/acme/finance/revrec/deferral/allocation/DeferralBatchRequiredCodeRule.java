package com.acme.finance.revrec.deferral.allocation;

import java.util.ArrayList;
import java.util.List;

public record DeferralBatchRequiredCodeRule(String message) implements DeferralBatchRule {
    @Override
    public List<String> check(DeferralBatch item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
