package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientCashPositionTargetAllowedInvoiceRefRule(
        List<String> allowed) implements LenientCashPositionTargetRule {
    @Override
    public List<String> check(LenientCashPositionTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is out of range", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
