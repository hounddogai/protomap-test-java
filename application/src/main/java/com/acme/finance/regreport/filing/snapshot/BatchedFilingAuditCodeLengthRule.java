package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record BatchedFilingAuditCodeLengthRule(int maxLength) implements BatchedFilingAuditRule {
    @Override
    public List<String> check(BatchedFilingAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
