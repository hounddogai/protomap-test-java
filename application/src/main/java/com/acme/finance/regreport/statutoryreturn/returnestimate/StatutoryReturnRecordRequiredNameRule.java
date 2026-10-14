package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnRecordRequiredNameRule(String message) implements StatutoryReturnRecordRule {
    @Override
    public List<String> check(StatutoryReturnRecord item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
