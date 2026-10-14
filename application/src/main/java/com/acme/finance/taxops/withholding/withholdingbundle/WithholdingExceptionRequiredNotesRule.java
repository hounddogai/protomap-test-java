package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.List;

public record WithholdingExceptionRequiredNotesRule(String message) implements WithholdingExceptionRule {
    @Override
    public List<String> check(WithholdingException item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
