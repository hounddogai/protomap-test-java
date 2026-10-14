package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain templates. Empty fields match all. */
public record ApprovalChainTemplateQuery(String channel, double minMargin, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainTemplate item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainTemplate> apply(List<ApprovalChainTemplate> items) {
        List<ApprovalChainTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
