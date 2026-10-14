package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.ArrayList;
import java.util.List;

public record StrictSpendLimitExceptionArchivedGuardRule(double limit) implements StrictSpendLimitExceptionRule {
    @Override
    public List<String> check(StrictSpendLimitException item) {
        if (item.isArchived() && item.getInterestRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("interest rate %s exceeds %s while archived", item.getInterestRate(), limit)));
        }
        return new ArrayList<>();
    }
}
