package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedSpendLimitReservationAllowedLedgerCodeRule(
        List<String> allowed) implements CappedSpendLimitReservationRule {
    @Override
    public List<String> check(CappedSpendLimitReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLedgerCode()))) {
            return new ArrayList<>(List.of(String.format("ledger code %s is missing", item.getLedgerCode())));
        }
        return new ArrayList<>();
    }
}
