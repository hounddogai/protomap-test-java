package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual limit breach proposals. Empty fields match all. */
public record ManualLimitBreachProposalQuery(String unit, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(ManualLimitBreachProposal item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<ManualLimitBreachProposal> apply(List<ManualLimitBreachProposal> items) {
        List<ManualLimitBreachProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
