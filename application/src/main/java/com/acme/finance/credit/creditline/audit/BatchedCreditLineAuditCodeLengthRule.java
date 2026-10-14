package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record BatchedCreditLineAuditCodeLengthRule(int maxLength) implements BatchedCreditLineAuditRule {
    @Override
    public List<String> check(BatchedCreditLineAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
