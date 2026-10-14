package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record BatchedCreditLineAuditRequiredPhoneRule(String message) implements BatchedCreditLineAuditRule {
    @Override
    public List<String> check(BatchedCreditLineAudit item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
