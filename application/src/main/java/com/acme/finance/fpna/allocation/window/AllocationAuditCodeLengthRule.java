package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record AllocationAuditCodeLengthRule(int maxLength) implements AllocationAuditRule {
    @Override
    public List<String> check(AllocationAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
