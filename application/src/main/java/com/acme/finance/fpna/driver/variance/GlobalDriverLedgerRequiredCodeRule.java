package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverLedgerRequiredCodeRule(String message) implements GlobalDriverLedgerRule {
    @Override
    public List<String> check(GlobalDriverLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
