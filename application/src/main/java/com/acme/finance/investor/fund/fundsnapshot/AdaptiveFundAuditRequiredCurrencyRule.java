package com.acme.finance.investor.fund.fundsnapshot;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveFundAuditRequiredCurrencyRule(String message) implements AdaptiveFundAuditRule {
    @Override
    public List<String> check(AdaptiveFundAudit item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
