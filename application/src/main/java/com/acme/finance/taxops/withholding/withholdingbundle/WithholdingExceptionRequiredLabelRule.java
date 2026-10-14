package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.List;

public record WithholdingExceptionRequiredLabelRule(String message) implements WithholdingExceptionRule {
    @Override
    public List<String> check(WithholdingException item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
