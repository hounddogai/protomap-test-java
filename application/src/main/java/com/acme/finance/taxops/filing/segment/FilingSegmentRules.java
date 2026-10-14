package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public final class FilingSegmentRules {
    private FilingSegmentRules() {}

    public static FilingSegmentValidator defaultFilingSegmentValidator() {
        return new FilingSegmentValidator(
                new ArrayList<>(List.of(
                        new FilingSegmentCurrencyLengthRule(64),
                        new FilingSegmentFloorValueRangeRule(5.0, 1440.8),
                        new FilingSegmentCodeLengthRule(86400),
                        new FilingSegmentBatchSizeRangeRule(32, 3600))));
    }
}
