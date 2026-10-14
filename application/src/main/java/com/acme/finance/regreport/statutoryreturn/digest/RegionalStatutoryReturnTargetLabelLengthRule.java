package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.List;

public record RegionalStatutoryReturnTargetLabelLengthRule(int maxLength) implements RegionalStatutoryReturnTargetRule {
    @Override
    public List<String> check(RegionalStatutoryReturnTarget item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
