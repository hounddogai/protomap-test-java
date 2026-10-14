package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public record WithholdingAuditRequiredCodeRule(String message) implements WithholdingAuditRule {
    @Override
    public List<String> check(WithholdingAudit item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
