package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal statutory return ledgers. Empty fields match all. */
public record SeasonalStatutoryReturnLedgerQuery(
        String label,
        double minInterestRate,
        List<String> statuses,
        int limit) {
    public boolean matches(SeasonalStatutoryReturnLedger item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalStatutoryReturnLedger> apply(List<SeasonalStatutoryReturnLedger> items) {
        List<SeasonalStatutoryReturnLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
