package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveBankStatementQuotaBookingDateRangeRule(
        int min,
        int max) implements AdaptiveBankStatementQuotaRule {
    @Override
    public List<String> check(AdaptiveBankStatementQuota item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
