package com.acme.finance.spendctl.receipt.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientReceiptVarianceRequiredNameRule(String message) implements LenientReceiptVarianceRule {
    @Override
    public List<String> check(LenientReceiptVariance item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
