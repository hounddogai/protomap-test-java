package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;

public record CovenantBatchCodeLengthRule(int maxLength) implements CovenantBatchRule {
    @Override
    public List<String> check(CovenantBatch item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
