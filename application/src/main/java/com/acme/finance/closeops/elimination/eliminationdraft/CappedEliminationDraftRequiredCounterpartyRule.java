package com.acme.finance.closeops.elimination.eliminationdraft;

import java.util.ArrayList;
import java.util.List;

public record CappedEliminationDraftRequiredCounterpartyRule(String message) implements CappedEliminationDraftRule {
    @Override
    public List<String> check(CappedEliminationDraft item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
