package com.acme.finance.taxops.filing.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class FilingRecordRules {
    private FilingRecordRules() {}

    public static FilingRecordValidator defaultFilingRecordValidator() {
        return new FilingRecordValidator(
                new ArrayList<>(List.of(
                        new FilingRecordExposureRangeRule(9.6, 4647.8),
                        new FilingRecordCodeLengthRule(1000),
                        new FilingRecordLabelLengthRule(3600))));
    }
}
