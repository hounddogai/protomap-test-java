package com.acme.finance.investor.fund.fundsnapshot;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveFundAuditCodeLengthRule(int maxLength) implements AdaptiveFundAuditRule {
    @Override
    public List<String> check(AdaptiveFundAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
