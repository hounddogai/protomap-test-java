package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CovenantTargetAllowedRegionRule(List<String> allowed) implements CovenantTargetRule {
    @Override
    public List<String> check(CovenantTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is stale", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
