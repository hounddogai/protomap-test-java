package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;

public record CashPositionManifestTitleLengthRule(int maxLength) implements CashPositionManifestRule {
    @Override
    public List<String> check(CashPositionManifest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
