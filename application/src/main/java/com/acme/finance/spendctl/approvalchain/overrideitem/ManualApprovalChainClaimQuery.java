package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual approval chain claims. Empty fields match all. */
public record ManualApprovalChainClaimQuery(String locale, int minVersion, List<String> statuses, int limit) {
    public boolean matches(ManualApprovalChainClaim item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualApprovalChainClaim> apply(List<ManualApprovalChainClaim> items) {
        List<ManualApprovalChainClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
