package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public record DeferralRecordRequiredCounterpartyRule(String message) implements DeferralRecordRule {
    @Override
    public List<String> check(DeferralRecord item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
