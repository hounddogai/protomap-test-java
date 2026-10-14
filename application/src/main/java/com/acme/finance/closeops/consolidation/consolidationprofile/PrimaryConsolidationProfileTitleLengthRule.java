package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationProfileTitleLengthRule(int maxLength) implements PrimaryConsolidationProfileRule {
    @Override
    public List<String> check(PrimaryConsolidationProfile item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
