package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;

public record TieredFundDigestDescriptionLengthRule(int maxLength) implements TieredFundDigestRule {
    @Override
    public List<String> check(TieredFundDigest item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
