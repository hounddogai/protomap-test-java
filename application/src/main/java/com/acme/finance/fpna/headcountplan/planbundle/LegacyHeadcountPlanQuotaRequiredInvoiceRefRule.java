package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyHeadcountPlanQuotaRequiredInvoiceRefRule(String message) implements LegacyHeadcountPlanQuotaRule {
    @Override
    public List<String> check(LegacyHeadcountPlanQuota item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
