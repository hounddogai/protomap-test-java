package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DriverTargetAllowedRegionRule(List<String> allowed) implements DriverTargetRule {
    @Override
    public List<String> check(DriverTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is blocked", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
