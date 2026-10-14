package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects withholding proposals. Empty fields match all. */
public record WithholdingProposalQuery(String unit, double minExposure, List<String> statuses, int limit) {
    public boolean matches(WithholdingProposal item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<WithholdingProposal> apply(List<WithholdingProposal> items) {
        List<WithholdingProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
