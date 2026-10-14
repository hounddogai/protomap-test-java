package com.acme.finance.regreport.attestation.mapping;

import java.util.Map;

public record SegmentAdaptiveAttestationPolicyAdjuster(
        Map<String, Double> factors) implements AdaptiveAttestationPolicyModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(AdaptiveAttestationPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
