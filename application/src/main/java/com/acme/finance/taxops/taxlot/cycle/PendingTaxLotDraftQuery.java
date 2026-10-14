package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending tax lot drafts. Empty fields match all. */
public record PendingTaxLotDraftQuery(String name, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(PendingTaxLotDraft item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingTaxLotDraft> apply(List<PendingTaxLotDraft> items) {
        List<PendingTaxLotDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
