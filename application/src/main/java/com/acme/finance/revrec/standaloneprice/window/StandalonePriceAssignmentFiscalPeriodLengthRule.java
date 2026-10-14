package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceAssignmentFiscalPeriodLengthRule(int maxLength) implements StandalonePriceAssignmentRule {
    @Override
    public List<String> check(StandalonePriceAssignment item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
