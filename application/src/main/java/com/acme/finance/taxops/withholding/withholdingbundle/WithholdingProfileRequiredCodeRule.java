package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.List;

public record WithholdingProfileRequiredCodeRule(String message) implements WithholdingProfileRule {
    @Override
    public List<String> check(WithholdingProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
