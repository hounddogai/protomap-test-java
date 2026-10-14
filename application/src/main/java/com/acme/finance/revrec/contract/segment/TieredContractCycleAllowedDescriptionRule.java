package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredContractCycleAllowedDescriptionRule(List<String> allowed) implements TieredContractCycleRule {
    @Override
    public List<String> check(TieredContractCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is missing", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
