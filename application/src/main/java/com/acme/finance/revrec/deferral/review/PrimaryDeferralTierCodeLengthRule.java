package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDeferralTierCodeLengthRule(int maxLength) implements PrimaryDeferralTierRule {
    @Override
    public List<String> check(PrimaryDeferralTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
