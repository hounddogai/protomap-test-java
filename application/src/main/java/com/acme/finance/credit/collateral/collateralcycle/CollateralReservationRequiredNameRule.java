package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;
import java.util.List;

public record CollateralReservationRequiredNameRule(String message) implements CollateralReservationRule {
    @Override
    public List<String> check(CollateralReservation item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
