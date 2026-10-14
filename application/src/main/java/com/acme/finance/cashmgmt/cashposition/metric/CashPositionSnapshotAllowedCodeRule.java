package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CashPositionSnapshotAllowedCodeRule(List<String> allowed) implements CashPositionSnapshotRule {
    @Override
    public List<String> check(CashPositionSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
