package com.acme.finance.taxops.filing.adjustment;

import java.util.ArrayList;
import java.util.List;

public record FilingAuditGlAccountLengthRule(int maxLength) implements FilingAuditRule {
    @Override
    public List<String> check(FilingAudit item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
