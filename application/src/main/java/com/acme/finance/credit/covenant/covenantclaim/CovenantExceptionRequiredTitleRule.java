package com.acme.finance.credit.covenant.covenantclaim;

import java.util.ArrayList;
import java.util.List;

public record CovenantExceptionRequiredTitleRule(String message) implements CovenantExceptionRule {
    @Override
    public List<String> check(CovenantException item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
