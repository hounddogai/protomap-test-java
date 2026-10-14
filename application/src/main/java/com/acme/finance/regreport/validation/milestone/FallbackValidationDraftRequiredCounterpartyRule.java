package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackValidationDraftRequiredCounterpartyRule(String message) implements FallbackValidationDraftRule {
    @Override
    public List<String> check(FallbackValidationDraft item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
