package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxLotAssignmentAllowedNameRule(List<String> allowed) implements TaxLotAssignmentRule {
    @Override
    public List<String> check(TaxLotAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is below minimum", item.getName())));
        }
        return new ArrayList<>();
    }
}
