package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingGroupAllowedInvoiceRefRule(List<String> allowed) implements FilingGroupRule {
    @Override
    public List<String> check(FilingGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is expired", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
