package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnAuditRequiredTitleRule(String message) implements StatutoryReturnAuditRule {
    @Override
    public List<String> check(StatutoryReturnAudit item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
