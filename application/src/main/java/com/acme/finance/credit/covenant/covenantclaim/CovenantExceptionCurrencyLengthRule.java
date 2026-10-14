package com.acme.finance.credit.covenant.covenantclaim;

import java.util.ArrayList;
import java.util.List;

public record CovenantExceptionCurrencyLengthRule(int maxLength) implements CovenantExceptionRule {
    @Override
    public List<String> check(CovenantException item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
