package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects receipt templates. Empty fields match all. */
public record ReceiptTemplateQuery(String locale, int minRetries, List<String> statuses, int limit) {
    public boolean matches(ReceiptTemplate item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ReceiptTemplate> apply(List<ReceiptTemplate> items) {
        List<ReceiptTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
