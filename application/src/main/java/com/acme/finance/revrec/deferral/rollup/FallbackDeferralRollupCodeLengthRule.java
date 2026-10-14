package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralRollupCodeLengthRule(int maxLength) implements FallbackDeferralRollupRule {
    @Override
    public List<String> check(FallbackDeferralRollup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
