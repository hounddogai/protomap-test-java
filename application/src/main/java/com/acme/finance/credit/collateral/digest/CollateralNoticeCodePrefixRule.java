package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CollateralNoticeCodePrefixRule(String prefix) implements CollateralNoticeRule {
    @Override
    public List<String> check(CollateralNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
