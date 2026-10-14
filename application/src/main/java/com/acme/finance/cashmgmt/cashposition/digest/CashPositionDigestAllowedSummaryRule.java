package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CashPositionDigestAllowedSummaryRule(List<String> allowed) implements CashPositionDigestRule {
    @Override
    public List<String> check(CashPositionDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is not allowed", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
