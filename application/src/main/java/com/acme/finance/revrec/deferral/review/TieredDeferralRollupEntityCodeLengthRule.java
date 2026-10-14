package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public record TieredDeferralRollupEntityCodeLengthRule(int maxLength) implements TieredDeferralRollupRule {
    @Override
    public List<String> check(TieredDeferralRollup item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
