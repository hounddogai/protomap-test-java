package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ManualNavRecordRequiredCounterpartyRule(String message) implements ManualNavRecordRule {
    @Override
    public List<String> check(ManualNavRecord item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
