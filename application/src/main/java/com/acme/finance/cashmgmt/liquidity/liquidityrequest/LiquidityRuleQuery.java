package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects liquidity rules. Empty fields match all. */
public record LiquidityRuleQuery(String source, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(LiquidityRule item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LiquidityRule> apply(List<LiquidityRule> items) {
        List<LiquidityRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
