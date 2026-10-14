package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;

public record RollingStatutoryReturnAuditRequiredCodeRule(String message) implements RollingStatutoryReturnAuditRule {
    @Override
    public List<String> check(RollingStatutoryReturnAudit item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
