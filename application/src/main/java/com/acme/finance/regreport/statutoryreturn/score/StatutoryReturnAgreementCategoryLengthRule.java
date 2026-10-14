package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnAgreementCategoryLengthRule(int maxLength) implements StatutoryReturnAgreementRule {
    @Override
    public List<String> check(StatutoryReturnAgreement item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
