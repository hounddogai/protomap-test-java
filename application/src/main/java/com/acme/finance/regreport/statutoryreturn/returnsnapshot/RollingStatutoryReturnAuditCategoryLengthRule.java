package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;

public record RollingStatutoryReturnAuditCategoryLengthRule(int maxLength) implements RollingStatutoryReturnAuditRule {
    @Override
    public List<String> check(RollingStatutoryReturnAudit item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
