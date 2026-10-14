package com.acme.finance.investor.fund.fundsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictFundSnapshotAllowedInvoiceRefRule(List<String> allowed) implements StrictFundSnapshotRule {
    @Override
    public List<String> check(StrictFundSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is too long", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
