package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public record CappedSweepTemplateExternalRefLengthRule(int maxLength) implements CappedSweepTemplateRule {
    @Override
    public List<String> check(CappedSweepTemplate item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
