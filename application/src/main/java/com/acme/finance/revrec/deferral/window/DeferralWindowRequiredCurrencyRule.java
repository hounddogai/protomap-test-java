package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public record DeferralWindowRequiredCurrencyRule(String message) implements DeferralWindowRule {
    @Override
    public List<String> check(DeferralWindow item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
