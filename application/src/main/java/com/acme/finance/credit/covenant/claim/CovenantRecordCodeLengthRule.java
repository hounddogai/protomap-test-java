package com.acme.finance.credit.covenant.claim;

import java.util.ArrayList;
import java.util.List;

public record CovenantRecordCodeLengthRule(int maxLength) implements CovenantRecordRule {
    @Override
    public List<String> check(CovenantRecord item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
