package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictLiquidityNoticeAllowedNameRule(List<String> allowed) implements StrictLiquidityNoticeRule {
    @Override
    public List<String> check(StrictLiquidityNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is expired", item.getName())));
        }
        return new ArrayList<>();
    }
}
