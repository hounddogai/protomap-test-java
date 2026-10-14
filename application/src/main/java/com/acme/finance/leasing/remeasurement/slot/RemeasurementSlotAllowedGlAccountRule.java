package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RemeasurementSlotAllowedGlAccountRule(List<String> allowed) implements RemeasurementSlotRule {
    @Override
    public List<String> check(RemeasurementSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is duplicated", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
