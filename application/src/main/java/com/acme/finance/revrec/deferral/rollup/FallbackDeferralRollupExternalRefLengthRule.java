package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralRollupExternalRefLengthRule(int maxLength) implements FallbackDeferralRollupRule {
    @Override
    public List<String> check(FallbackDeferralRollup item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
