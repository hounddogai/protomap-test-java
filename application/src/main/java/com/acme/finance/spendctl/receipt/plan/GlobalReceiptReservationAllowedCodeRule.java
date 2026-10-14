package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalReceiptReservationAllowedCodeRule(List<String> allowed) implements GlobalReceiptReservationRule {
    @Override
    public List<String> check(GlobalReceiptReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
