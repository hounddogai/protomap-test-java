package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public record ManualAmortizationDigestRequiredCodeRule(String message) implements ManualAmortizationDigestRule {
    @Override
    public List<String> check(ManualAmortizationDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
