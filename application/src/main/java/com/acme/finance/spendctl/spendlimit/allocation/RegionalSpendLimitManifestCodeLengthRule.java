package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.List;

public record RegionalSpendLimitManifestCodeLengthRule(int maxLength) implements RegionalSpendLimitManifestRule {
    @Override
    public List<String> check(RegionalSpendLimitManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
