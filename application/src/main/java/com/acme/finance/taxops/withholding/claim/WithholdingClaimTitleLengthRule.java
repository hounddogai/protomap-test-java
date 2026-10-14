package com.acme.finance.taxops.withholding.claim;

import java.util.ArrayList;
import java.util.List;

public record WithholdingClaimTitleLengthRule(int maxLength) implements WithholdingClaimRule {
    @Override
    public List<String> check(WithholdingClaim item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
