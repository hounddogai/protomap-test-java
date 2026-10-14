package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public record PendingStatutoryReturnScoreEntityCodeLengthRule(
        int maxLength) implements PendingStatutoryReturnScoreRule {
    @Override
    public List<String> check(PendingStatutoryReturnScore item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
