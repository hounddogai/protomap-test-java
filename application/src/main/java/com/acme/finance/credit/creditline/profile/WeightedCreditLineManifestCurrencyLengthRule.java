package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineManifestCurrencyLengthRule(int maxLength) implements WeightedCreditLineManifestRule {
    @Override
    public List<String> check(WeightedCreditLineManifest item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
