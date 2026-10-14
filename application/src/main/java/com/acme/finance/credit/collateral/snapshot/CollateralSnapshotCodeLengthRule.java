package com.acme.finance.credit.collateral.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CollateralSnapshotCodeLengthRule(int maxLength) implements CollateralSnapshotRule {
    @Override
    public List<String> check(CollateralSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
