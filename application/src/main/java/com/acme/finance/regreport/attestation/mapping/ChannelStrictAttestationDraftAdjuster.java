package com.acme.finance.regreport.attestation.mapping;

import java.util.Map;

public record ChannelStrictAttestationDraftAdjuster(
        Map<String, Double> factors) implements StrictAttestationDraftModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(StrictAttestationDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
