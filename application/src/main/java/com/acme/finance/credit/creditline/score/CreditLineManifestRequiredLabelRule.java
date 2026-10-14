package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public record CreditLineManifestRequiredLabelRule(String message) implements CreditLineManifestRule {
    @Override
    public List<String> check(CreditLineManifest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
