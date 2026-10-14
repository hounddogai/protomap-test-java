package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.List;

public record WithholdingRequestRequiredNameRule(String message) implements WithholdingRequestRule {
    @Override
    public List<String> check(WithholdingRequest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
