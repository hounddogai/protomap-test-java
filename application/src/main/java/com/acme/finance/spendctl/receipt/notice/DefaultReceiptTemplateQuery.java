package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default receipt templates. Empty fields match all. */
public record DefaultReceiptTemplateQuery(String label, int minPriority, List<String> statuses, int limit) {
    public boolean matches(DefaultReceiptTemplate item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultReceiptTemplate> apply(List<DefaultReceiptTemplate> items) {
        List<DefaultReceiptTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
