package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped scenario notices. Empty fields match all. */
public record CappedScenarioNoticeQuery(String category, int minLimit, List<String> statuses, int limit) {
    public boolean matches(CappedScenarioNotice item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedScenarioNotice> apply(List<CappedScenarioNotice> items) {
        List<CappedScenarioNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
