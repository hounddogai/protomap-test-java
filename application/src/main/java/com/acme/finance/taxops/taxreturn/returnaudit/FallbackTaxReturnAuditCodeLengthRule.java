package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.ArrayList;
import java.util.List;

public record FallbackTaxReturnAuditCodeLengthRule(int maxLength) implements FallbackTaxReturnAuditRule {
    @Override
    public List<String> check(FallbackTaxReturnAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
