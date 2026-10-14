package com.acme.finance.credit.collateral.assignment;

import java.util.ArrayList;
import java.util.List;

public record CollateralManifestCodeLengthRule(int maxLength) implements CollateralManifestRule {
    @Override
    public List<String> check(CollateralManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
