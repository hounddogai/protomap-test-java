package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingBankStatementReservationAllowedCodeRule(
        List<String> allowed) implements RollingBankStatementReservationRule {
    @Override
    public List<String> check(RollingBankStatementReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
