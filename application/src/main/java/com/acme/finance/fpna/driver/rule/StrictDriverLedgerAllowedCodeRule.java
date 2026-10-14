package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictDriverLedgerAllowedCodeRule(List<String> allowed) implements StrictDriverLedgerRule {
    @Override
    public List<String> check(StrictDriverLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
