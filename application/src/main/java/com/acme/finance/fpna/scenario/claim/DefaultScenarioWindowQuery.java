package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default scenario windows. Empty fields match all. */
public record DefaultScenarioWindowQuery(String source, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(DefaultScenarioWindow item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultScenarioWindow> apply(List<DefaultScenarioWindow> items) {
        List<DefaultScenarioWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
