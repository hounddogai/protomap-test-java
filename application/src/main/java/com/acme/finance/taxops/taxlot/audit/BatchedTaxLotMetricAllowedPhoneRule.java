package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedTaxLotMetricAllowedPhoneRule(List<String> allowed) implements BatchedTaxLotMetricRule {
    @Override
    public List<String> check(BatchedTaxLotMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is expired", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
