package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default approval chain profiles. Empty fields match all. */
public record DefaultApprovalChainProfileQuery(String country, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(DefaultApprovalChainProfile item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<DefaultApprovalChainProfile> apply(List<DefaultApprovalChainProfile> items) {
        List<DefaultApprovalChainProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
