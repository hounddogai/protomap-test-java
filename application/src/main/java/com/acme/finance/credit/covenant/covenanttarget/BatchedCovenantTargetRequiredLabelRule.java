package com.acme.finance.credit.covenant.covenanttarget;

import java.util.ArrayList;
import java.util.List;

public record BatchedCovenantTargetRequiredLabelRule(String message) implements BatchedCovenantTargetRule {
    @Override
    public List<String> check(BatchedCovenantTarget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
