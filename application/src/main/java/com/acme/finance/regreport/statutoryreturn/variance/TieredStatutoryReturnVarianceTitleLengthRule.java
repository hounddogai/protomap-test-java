package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public record TieredStatutoryReturnVarianceTitleLengthRule(int maxLength) implements TieredStatutoryReturnVarianceRule {
    @Override
    public List<String> check(TieredStatutoryReturnVariance item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
