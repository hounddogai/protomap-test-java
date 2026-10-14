package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AmortizationBaselineAllowedInvoiceRefRule(List<String> allowed) implements AmortizationBaselineRule {
    @Override
    public List<String> check(AmortizationBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is too long", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
