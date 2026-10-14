package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public record GlobalWithholdingDigestTitleLengthRule(int maxLength) implements GlobalWithholdingDigestRule {
    @Override
    public List<String> check(GlobalWithholdingDigest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
