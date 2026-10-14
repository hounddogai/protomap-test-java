package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAllocationRecordRules {
    private LegacyAllocationRecordRules() {}

    public static LegacyAllocationRecordValidator defaultLegacyAllocationRecordValidator() {
        return new LegacyAllocationRecordValidator(
                new ArrayList<>(List.of(
                        new LegacyAllocationRecordCodePrefixRule("Q"),
                        new LegacyAllocationRecordDurationMinutesRangeRule(16, 80),
                        new LegacyAllocationRecordCodeLengthRule(3600),
                        new LegacyAllocationRecordEndsAtRangeRule(80, 255),
                        new LegacyAllocationRecordPinnedGuardRule(80))));
    }
}
