package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleManifestAllowedEntityCodeRule(
        List<String> allowed) implements PaymentScheduleManifestRule {
    @Override
    public List<String> check(PaymentScheduleManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is stale", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
