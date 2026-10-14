package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.List;

public record RegionalBankStatementQuotaChannelLengthRule(int maxLength) implements RegionalBankStatementQuotaRule {
    @Override
    public List<String> check(RegionalBankStatementQuota item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
