package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public record ManualStatutoryReturnEstimateExternalRefLengthRule(
        int maxLength) implements ManualStatutoryReturnEstimateRule {
    @Override
    public List<String> check(ManualStatutoryReturnEstimate item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
