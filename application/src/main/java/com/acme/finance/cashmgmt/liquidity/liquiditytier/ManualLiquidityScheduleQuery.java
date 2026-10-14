package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual liquidity schedules. Empty fields match all. */
public record ManualLiquidityScheduleQuery(String title, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(ManualLiquiditySchedule item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualLiquiditySchedule> apply(List<ManualLiquiditySchedule> items) {
        List<ManualLiquiditySchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
