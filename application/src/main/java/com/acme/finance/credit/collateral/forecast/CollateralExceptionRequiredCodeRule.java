package com.acme.finance.credit.collateral.forecast;

import java.util.ArrayList;
import java.util.List;

public record CollateralExceptionRequiredCodeRule(String message) implements CollateralExceptionRule {
    @Override
    public List<String> check(CollateralException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
