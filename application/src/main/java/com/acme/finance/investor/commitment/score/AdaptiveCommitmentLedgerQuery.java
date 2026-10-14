package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive commitment ledgers. Empty fields match all. */
public record AdaptiveCommitmentLedgerQuery(String channel, double minExposure, List<String> statuses, int limit) {
    public boolean matches(AdaptiveCommitmentLedger item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveCommitmentLedger> apply(List<AdaptiveCommitmentLedger> items) {
        List<AdaptiveCommitmentLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
