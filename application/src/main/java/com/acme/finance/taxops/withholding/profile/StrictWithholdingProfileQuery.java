package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict withholding profiles. Empty fields match all. */
public record StrictWithholdingProfileQuery(String channel, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(StrictWithholdingProfile item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictWithholdingProfile> apply(List<StrictWithholdingProfile> items) {
        List<StrictWithholdingProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
