package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default standalone price proposals. Empty fields match all. */
public record DefaultStandalonePriceProposalQuery(String region, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(DefaultStandalonePriceProposal item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultStandalonePriceProposal> apply(List<DefaultStandalonePriceProposal> items) {
        List<DefaultStandalonePriceProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
