package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public record TieredDeferralRollupCodeLengthRule(int maxLength) implements TieredDeferralRollupRule {
    @Override
    public List<String> check(TieredDeferralRollup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
