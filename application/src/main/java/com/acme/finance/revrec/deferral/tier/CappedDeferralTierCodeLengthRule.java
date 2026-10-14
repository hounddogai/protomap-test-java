package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralTierCodeLengthRule(int maxLength) implements CappedDeferralTierRule {
    @Override
    public List<String> check(CappedDeferralTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
