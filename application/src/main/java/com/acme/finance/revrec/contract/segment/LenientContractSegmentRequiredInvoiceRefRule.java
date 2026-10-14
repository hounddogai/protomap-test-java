package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public record LenientContractSegmentRequiredInvoiceRefRule(String message) implements LenientContractSegmentRule {
    @Override
    public List<String> check(LenientContractSegment item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
