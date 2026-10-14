package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredAmortizationSnapshotAllowedNameRule(
        List<String> allowed) implements TieredAmortizationSnapshotRule {
    @Override
    public List<String> check(TieredAmortizationSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is duplicated", item.getName())));
        }
        return new ArrayList<>();
    }
}
