package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public record CappedStatutoryReturnVarianceLabelLengthRule(int maxLength) implements CappedStatutoryReturnVarianceRule {
    @Override
    public List<String> check(CappedStatutoryReturnVariance item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
