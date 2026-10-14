package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ExposureSlotAllowedUnitRule(List<String> allowed) implements ExposureSlotRule {
    @Override
    public List<String> check(ExposureSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is stale", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
