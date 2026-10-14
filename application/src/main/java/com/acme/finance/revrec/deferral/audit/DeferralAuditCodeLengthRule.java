package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;

public record DeferralAuditCodeLengthRule(int maxLength) implements DeferralAuditRule {
    @Override
    public List<String> check(DeferralAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
