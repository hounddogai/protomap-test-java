package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record FundManifestCodeLengthRule(int maxLength) implements FundManifestRule {
    @Override
    public List<String> check(FundManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
