package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped scenario summaries. Empty fields match all. */
public record CappedScenarioSummaryQuery(String channel, int minRetries, List<String> statuses, int limit) {
    public boolean matches(CappedScenarioSummary item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedScenarioSummary> apply(List<CappedScenarioSummary> items) {
        List<CappedScenarioSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
