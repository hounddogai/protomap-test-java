package com.acme.finance.investor.capitalcall.budget;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallQuotaRequiredNotesRule(String message) implements CapitalCallQuotaRule {
    @Override
    public List<String> check(CapitalCallQuota item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
