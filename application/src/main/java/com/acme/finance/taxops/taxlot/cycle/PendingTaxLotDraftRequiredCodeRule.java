package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxLotDraftRequiredCodeRule(String message) implements PendingTaxLotDraftRule {
    @Override
    public List<String> check(PendingTaxLotDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
