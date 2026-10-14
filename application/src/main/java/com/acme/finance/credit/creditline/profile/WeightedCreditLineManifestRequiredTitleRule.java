package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineManifestRequiredTitleRule(String message) implements WeightedCreditLineManifestRule {
    @Override
    public List<String> check(WeightedCreditLineManifest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
