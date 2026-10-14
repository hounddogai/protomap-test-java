package com.acme.finance.fpna.variance.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalVarianceSlotAllowedRegionRule(List<String> allowed) implements RegionalVarianceSlotRule {
    @Override
    public List<String> check(RegionalVarianceSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is unknown", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
