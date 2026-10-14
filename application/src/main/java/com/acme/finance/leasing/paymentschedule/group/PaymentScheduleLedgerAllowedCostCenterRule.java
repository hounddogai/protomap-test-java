package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleLedgerAllowedCostCenterRule(List<String> allowed) implements PaymentScheduleLedgerRule {
    @Override
    public List<String> check(PaymentScheduleLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is stale", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
