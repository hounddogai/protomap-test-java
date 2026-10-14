package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientLiquidityScheduleAllowedCodeRule(List<String> allowed) implements LenientLiquidityScheduleRule {
    @Override
    public List<String> check(LenientLiquiditySchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
