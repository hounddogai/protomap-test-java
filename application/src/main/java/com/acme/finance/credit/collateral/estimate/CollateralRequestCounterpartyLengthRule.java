package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public record CollateralRequestCounterpartyLengthRule(int maxLength) implements CollateralRequestRule {
    @Override
    public List<String> check(CollateralRequest item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
