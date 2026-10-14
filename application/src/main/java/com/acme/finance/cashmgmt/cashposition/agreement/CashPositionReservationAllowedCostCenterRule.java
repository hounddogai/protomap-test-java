package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CashPositionReservationAllowedCostCenterRule(
        List<String> allowed) implements CashPositionReservationRule {
    @Override
    public List<String> check(CashPositionReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is stale", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
