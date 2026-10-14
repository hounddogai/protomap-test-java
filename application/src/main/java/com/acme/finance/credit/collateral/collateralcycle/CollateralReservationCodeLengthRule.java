package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;
import java.util.List;

public record CollateralReservationCodeLengthRule(int maxLength) implements CollateralReservationRule {
    @Override
    public List<String> check(CollateralReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
