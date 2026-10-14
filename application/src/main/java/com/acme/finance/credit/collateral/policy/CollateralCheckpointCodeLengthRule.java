package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;

public record CollateralCheckpointCodeLengthRule(int maxLength) implements CollateralCheckpointRule {
    @Override
    public List<String> check(CollateralCheckpoint item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
