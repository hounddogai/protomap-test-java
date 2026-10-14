package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedScheduleLedgerAllowedCodeRule(List<String> allowed) implements BatchedScheduleLedgerRule {
    @Override
    public List<String> check(BatchedScheduleLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
