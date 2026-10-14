package com.acme.finance.closeops.consolidation.digest;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationDigestCodeLengthRule(int maxLength) implements ConsolidationDigestRule {
    @Override
    public List<String> check(ConsolidationDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
