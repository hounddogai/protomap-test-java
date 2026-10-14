package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralOverrideCodeLengthRule(int maxLength) implements FallbackDeferralOverrideRule {
    @Override
    public List<String> check(FallbackDeferralOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
