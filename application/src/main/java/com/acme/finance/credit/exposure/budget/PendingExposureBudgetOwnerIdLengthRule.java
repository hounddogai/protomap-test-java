package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;

public record PendingExposureBudgetOwnerIdLengthRule(int maxLength) implements PendingExposureBudgetRule {
    @Override
    public List<String> check(PendingExposureBudget item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
