package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling bank statement reservations. Empty fields match all. */
public record RollingBankStatementReservationQuery(String name, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(RollingBankStatementReservation item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingBankStatementReservation> apply(List<RollingBankStatementReservation> items) {
        List<RollingBankStatementReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
