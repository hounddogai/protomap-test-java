package com.acme.finance.investor.fund.fundsnapshot;

import java.util.ArrayList;
import java.util.List;

public record FundAuditRequiredSourceRule(String message) implements FundAuditRule {
    @Override
    public List<String> check(FundAudit item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
