package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;

public record CollateralEntryRequiredNameRule(String message) implements CollateralEntryRule {
    @Override
    public List<String> check(CollateralEntry item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
