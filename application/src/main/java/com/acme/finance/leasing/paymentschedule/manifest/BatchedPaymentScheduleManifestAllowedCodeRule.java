package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedPaymentScheduleManifestAllowedCodeRule(
        List<String> allowed) implements BatchedPaymentScheduleManifestRule {
    @Override
    public List<String> check(BatchedPaymentScheduleManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
