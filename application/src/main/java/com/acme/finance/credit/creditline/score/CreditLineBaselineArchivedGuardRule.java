package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public record CreditLineBaselineArchivedGuardRule(double limit) implements CreditLineBaselineRule {
    @Override
    public List<String> check(CreditLineBaseline item) {
        if (item.isArchived() && item.getInterestRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("interest rate %s exceeds %s while archived", item.getInterestRate(), limit)));
        }
        return new ArrayList<>();
    }
}
