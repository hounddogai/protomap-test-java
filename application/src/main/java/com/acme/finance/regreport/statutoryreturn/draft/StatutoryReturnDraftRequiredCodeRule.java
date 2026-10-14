package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnDraftRequiredCodeRule(String message) implements StatutoryReturnDraftRule {
    @Override
    public List<String> check(StatutoryReturnDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
