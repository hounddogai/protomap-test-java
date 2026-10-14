package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered consolidation proposals. Empty fields match all. */
public record TieredConsolidationProposalQuery(String locale, double minRate, List<String> statuses, int limit) {
    public boolean matches(TieredConsolidationProposal item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredConsolidationProposal> apply(List<TieredConsolidationProposal> items) {
        List<TieredConsolidationProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
