package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public record GlobalWithholdingDigestCodeLengthRule(int maxLength) implements GlobalWithholdingDigestRule {
    @Override
    public List<String> check(GlobalWithholdingDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
