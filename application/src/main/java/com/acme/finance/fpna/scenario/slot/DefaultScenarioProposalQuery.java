package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default scenario proposals. Empty fields match all. */
public record DefaultScenarioProposalQuery(String title, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(DefaultScenarioProposal item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultScenarioProposal> apply(List<DefaultScenarioProposal> items) {
        List<DefaultScenarioProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
