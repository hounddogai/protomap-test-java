package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalLeaseQuotaAllowedCurrencyRule(List<String> allowed) implements RegionalLeaseQuotaRule {
    @Override
    public List<String> check(RegionalLeaseQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCurrency()))) {
            return new ArrayList<>(List.of(String.format("currency %s is above maximum", item.getCurrency())));
        }
        return new ArrayList<>();
    }
}
