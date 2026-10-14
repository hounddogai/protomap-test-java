package com.acme.finance.spendctl.vendorspend.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record VendorSpendAuditAllowedCodeRule(List<String> allowed) implements VendorSpendAuditRule {
    @Override
    public List<String> check(VendorSpendAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
