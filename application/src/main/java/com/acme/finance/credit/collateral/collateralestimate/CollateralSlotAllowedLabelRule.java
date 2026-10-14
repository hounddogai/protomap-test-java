package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CollateralSlotAllowedLabelRule(List<String> allowed) implements CollateralSlotRule {
    @Override
    public List<String> check(CollateralSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is stale", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
