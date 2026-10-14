package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public record ManualRatingEntryRequiredCounterpartyRule(String message) implements ManualRatingEntryRule {
    @Override
    public List<String> check(ManualRatingEntry item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
