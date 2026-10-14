package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.List;

public record FallbackFundPreferenceOwnerIdLengthRule(int maxLength) implements FallbackFundPreferenceRule {
    @Override
    public List<String> check(FallbackFundPreference item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
