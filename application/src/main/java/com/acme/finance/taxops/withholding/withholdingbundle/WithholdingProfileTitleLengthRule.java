package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.List;

public record WithholdingProfileTitleLengthRule(int maxLength) implements WithholdingProfileRule {
    @Override
    public List<String> check(WithholdingProfile item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
