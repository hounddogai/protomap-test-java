package com.acme.finance.credit.exposure.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled exposure proposals. Empty fields match all. */
public record ScheduledExposureProposalQuery(String unit, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(ScheduledExposureProposal item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledExposureProposal> apply(List<ScheduledExposureProposal> items) {
        List<ScheduledExposureProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
