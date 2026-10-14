package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CovenantRecordAllowedCostCenterRule(List<String> allowed) implements CovenantRecordRule {
    @Override
    public List<String> check(CovenantRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is missing", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
