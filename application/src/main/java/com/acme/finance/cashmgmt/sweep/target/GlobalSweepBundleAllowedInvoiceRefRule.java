package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalSweepBundleAllowedInvoiceRefRule(List<String> allowed) implements GlobalSweepBundleRule {
    @Override
    public List<String> check(GlobalSweepBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is inconsistent", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
