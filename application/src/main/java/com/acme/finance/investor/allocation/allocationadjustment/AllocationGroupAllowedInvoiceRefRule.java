package com.acme.finance.investor.allocation.allocationadjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AllocationGroupAllowedInvoiceRefRule(List<String> allowed) implements AllocationGroupRule {
    @Override
    public List<String> check(AllocationGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is too long", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
