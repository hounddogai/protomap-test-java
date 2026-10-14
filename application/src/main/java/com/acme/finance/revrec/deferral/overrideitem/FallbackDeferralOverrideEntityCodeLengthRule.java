package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralOverrideEntityCodeLengthRule(int maxLength) implements FallbackDeferralOverrideRule {
    @Override
    public List<String> check(FallbackDeferralOverride item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
