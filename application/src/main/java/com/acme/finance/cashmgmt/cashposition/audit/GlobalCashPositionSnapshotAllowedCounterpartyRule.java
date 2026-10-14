package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalCashPositionSnapshotAllowedCounterpartyRule(
        List<String> allowed) implements GlobalCashPositionSnapshotRule {
    @Override
    public List<String> check(GlobalCashPositionSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is below minimum", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
