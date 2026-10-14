package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveStatutoryReturnDraftRequiredLabelRule(
        String message) implements AdaptiveStatutoryReturnDraftRule {
    @Override
    public List<String> check(AdaptiveStatutoryReturnDraft item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
