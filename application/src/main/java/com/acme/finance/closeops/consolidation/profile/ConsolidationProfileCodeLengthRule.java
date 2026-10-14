package com.acme.finance.closeops.consolidation.profile;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationProfileCodeLengthRule(int maxLength) implements ConsolidationProfileRule {
    @Override
    public List<String> check(ConsolidationProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
