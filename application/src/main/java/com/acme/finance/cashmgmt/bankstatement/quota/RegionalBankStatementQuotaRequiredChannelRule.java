package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.List;

public record RegionalBankStatementQuotaRequiredChannelRule(String message) implements RegionalBankStatementQuotaRule {
    @Override
    public List<String> check(RegionalBankStatementQuota item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
