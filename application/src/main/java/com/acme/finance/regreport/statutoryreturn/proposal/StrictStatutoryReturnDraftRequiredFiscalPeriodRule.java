package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnDraftRequiredFiscalPeriodRule(
        String message) implements StrictStatutoryReturnDraftRule {
    @Override
    public List<String> check(StrictStatutoryReturnDraft item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
