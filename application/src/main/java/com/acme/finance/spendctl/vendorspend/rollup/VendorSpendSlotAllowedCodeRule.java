package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record VendorSpendSlotAllowedCodeRule(List<String> allowed) implements VendorSpendSlotRule {
    @Override
    public List<String> check(VendorSpendSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
