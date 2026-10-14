package com.acme.finance.credit.collateral.assignment;

import java.util.ArrayList;
import java.util.List;

public record CollateralManifestNameLengthRule(int maxLength) implements CollateralManifestRule {
    @Override
    public List<String> check(CollateralManifest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
