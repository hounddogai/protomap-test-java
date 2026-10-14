package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineManifestTitleLengthRule(int maxLength) implements WeightedCreditLineManifestRule {
    @Override
    public List<String> check(WeightedCreditLineManifest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
