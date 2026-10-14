package com.acme.finance.fpna.driver.request;

import java.util.ArrayList;
import java.util.List;

public record DriverRequestCounterpartyLengthRule(int maxLength) implements DriverRequestRule {
    @Override
    public List<String> check(DriverRequest item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
