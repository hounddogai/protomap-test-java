package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineManifestRequiredCodeRule(String message) implements WeightedCreditLineManifestRule {
    @Override
    public List<String> check(WeightedCreditLineManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
