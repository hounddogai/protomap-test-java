package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnRecordCodeLengthRule(int maxLength) implements StatutoryReturnRecordRule {
    @Override
    public List<String> check(StatutoryReturnRecord item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
