package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AllocationRequestAllowedInvoiceRefRule(List<String> allowed) implements AllocationRequestRule {
    @Override
    public List<String> check(AllocationRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is missing", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
