package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CollateralReservationAllowedLabelRule(List<String> allowed) implements CollateralReservationRule {
    @Override
    public List<String> check(CollateralReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is stale", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
