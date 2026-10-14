package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AttestationQuotaAllowedSummaryRule(List<String> allowed) implements AttestationQuotaRule {
    @Override
    public List<String> check(AttestationQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is duplicated", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
