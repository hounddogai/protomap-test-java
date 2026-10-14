package com.acme.finance.taxops.nexus.baseline;

import java.util.ArrayList;
import java.util.List;

public final class NexusSegmentRules {
    private NexusSegmentRules() {}

    public static NexusSegmentValidator defaultNexusSegmentValidator() {
        return new NexusSegmentValidator(
                new ArrayList<>(List.of(
                        new NexusSegmentBatchSizeRangeRule(32, 255),
                        new NexusSegmentRequiredInvoiceRefRule("nexus segment needs a value"),
                        new NexusSegmentCodePrefixRule("ACM"))));
    }
}
