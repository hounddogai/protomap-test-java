package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict sweep proposals. Empty fields match all. */
public record StrictSweepProposalQuery(String channel, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(StrictSweepProposal item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictSweepProposal> apply(List<StrictSweepProposal> items) {
        List<StrictSweepProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
