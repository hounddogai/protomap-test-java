package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CashPositionSlotAllowedCostCenterRule(List<String> allowed) implements CashPositionSlotRule {
    @Override
    public List<String> check(CashPositionSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is below minimum", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
