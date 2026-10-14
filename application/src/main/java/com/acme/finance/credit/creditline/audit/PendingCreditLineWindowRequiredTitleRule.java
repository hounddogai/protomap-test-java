package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineWindowRequiredTitleRule(String message) implements PendingCreditLineWindowRule {
    @Override
    public List<String> check(PendingCreditLineWindow item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
