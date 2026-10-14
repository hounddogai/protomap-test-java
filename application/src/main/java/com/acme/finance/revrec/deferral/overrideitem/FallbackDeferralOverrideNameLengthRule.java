package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralOverrideNameLengthRule(int maxLength) implements FallbackDeferralOverrideRule {
    @Override
    public List<String> check(FallbackDeferralOverride item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
