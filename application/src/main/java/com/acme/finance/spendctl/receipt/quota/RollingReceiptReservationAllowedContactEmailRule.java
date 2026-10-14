package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingReceiptReservationAllowedContactEmailRule(
        List<String> allowed) implements RollingReceiptReservationRule {
    @Override
    public List<String> check(RollingReceiptReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is blocked", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
