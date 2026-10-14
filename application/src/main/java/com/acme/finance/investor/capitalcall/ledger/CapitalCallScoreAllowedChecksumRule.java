package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CapitalCallScoreAllowedChecksumRule(List<String> allowed) implements CapitalCallScoreRule {
    @Override
    public List<String> check(CapitalCallScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChecksum()))) {
            return new ArrayList<>(List.of(String.format("checksum %s is stale", item.getChecksum())));
        }
        return new ArrayList<>();
    }
}
