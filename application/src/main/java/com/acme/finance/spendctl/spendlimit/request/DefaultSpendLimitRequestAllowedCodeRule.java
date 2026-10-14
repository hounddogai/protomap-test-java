package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitRequestAllowedCodeRule(List<String> allowed) implements DefaultSpendLimitRequestRule {
    @Override
    public List<String> check(DefaultSpendLimitRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
