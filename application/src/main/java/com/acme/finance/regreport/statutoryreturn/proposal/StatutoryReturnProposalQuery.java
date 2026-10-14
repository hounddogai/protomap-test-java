package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return proposals. Empty fields match all. */
public record StatutoryReturnProposalQuery(String source, int minLimit, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnProposal item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<StatutoryReturnProposal> apply(List<StatutoryReturnProposal> items) {
        List<StatutoryReturnProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
