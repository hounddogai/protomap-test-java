package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseDraftRequiredInvoiceRefRule(String message) implements RightOfUseDraftRule {
    @Override
    public List<String> check(RightOfUseDraft item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
