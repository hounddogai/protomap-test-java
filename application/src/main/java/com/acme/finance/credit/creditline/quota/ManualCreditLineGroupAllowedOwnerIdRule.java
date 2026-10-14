package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualCreditLineGroupAllowedOwnerIdRule(List<String> allowed) implements ManualCreditLineGroupRule {
    @Override
    public List<String> check(ManualCreditLineGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is blocked", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
