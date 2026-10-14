package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalLiquidityMappingAllowedRegionRule(List<String> allowed) implements GlobalLiquidityMappingRule {
    @Override
    public List<String> check(GlobalLiquidityMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is expired", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
