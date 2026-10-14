package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record CovenantAuditCodeLengthRule(int maxLength) implements CovenantAuditRule {
    @Override
    public List<String> check(CovenantAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
