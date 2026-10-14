package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public record WithholdingDraftRequiredCodeRule(String message) implements WithholdingDraftRule {
    @Override
    public List<String> check(WithholdingDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
