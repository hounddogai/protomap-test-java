package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnBundleCodeLengthRule(int maxLength) implements SeasonalStatutoryReturnBundleRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
