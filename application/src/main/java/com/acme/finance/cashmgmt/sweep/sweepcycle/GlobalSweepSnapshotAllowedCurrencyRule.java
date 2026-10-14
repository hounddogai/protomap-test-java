package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalSweepSnapshotAllowedCurrencyRule(List<String> allowed) implements GlobalSweepSnapshotRule {
    @Override
    public List<String> check(GlobalSweepSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCurrency()))) {
            return new ArrayList<>(List.of(String.format("currency %s is missing", item.getCurrency())));
        }
        return new ArrayList<>();
    }
}
