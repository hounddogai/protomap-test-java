package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public record ManualStatutoryReturnScoreCodeLengthRule(int maxLength) implements ManualStatutoryReturnScoreRule {
    @Override
    public List<String> check(ManualStatutoryReturnScore item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
