package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;

public record DeferralRollupRequiredCodeRule(String message) implements DeferralRollupRule {
    @Override
    public List<String> check(DeferralRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
