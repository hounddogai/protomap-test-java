package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public record DriverAllocationCounterpartyLengthRule(int maxLength) implements DriverAllocationRule {
    @Override
    public List<String> check(DriverAllocation item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
