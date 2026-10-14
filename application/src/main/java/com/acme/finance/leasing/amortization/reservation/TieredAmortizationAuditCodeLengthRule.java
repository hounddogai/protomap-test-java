package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public record TieredAmortizationAuditCodeLengthRule(int maxLength) implements TieredAmortizationAuditRule {
    @Override
    public List<String> check(TieredAmortizationAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
