package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualAccrualWindowAllowedLabelRule(List<String> allowed) implements ManualAccrualWindowRule {
    @Override
    public List<String> check(ManualAccrualWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is expired", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
