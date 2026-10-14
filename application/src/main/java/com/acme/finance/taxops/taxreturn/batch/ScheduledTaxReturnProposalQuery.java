package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled tax return proposals. Empty fields match all. */
public record ScheduledTaxReturnProposalQuery(String title, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(ScheduledTaxReturnProposal item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledTaxReturnProposal> apply(List<ScheduledTaxReturnProposal> items) {
        List<ScheduledTaxReturnProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
