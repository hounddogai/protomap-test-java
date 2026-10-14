package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallAssignmentRequiredCounterpartyRule(String message) implements CapitalCallAssignmentRule {
    @Override
    public List<String> check(CapitalCallAssignment item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
