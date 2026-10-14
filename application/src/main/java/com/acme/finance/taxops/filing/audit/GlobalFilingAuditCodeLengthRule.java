package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingAuditCodeLengthRule(int maxLength) implements GlobalFilingAuditRule {
    @Override
    public List<String> check(GlobalFilingAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
