package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RollingStandalonePriceReviewFiscalPeriodLengthRule(
        int maxLength) implements RollingStandalonePriceReviewRule {
    @Override
    public List<String> check(RollingStandalonePriceReview item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
