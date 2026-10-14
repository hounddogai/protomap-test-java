package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public final class LegacyRightOfUsePreferenceRules {
    private LegacyRightOfUsePreferenceRules() {}

    public static LegacyRightOfUsePreferenceValidator defaultLegacyRightOfUsePreferenceValidator() {
        return new LegacyRightOfUsePreferenceValidator(
                new ArrayList<>(List.of(
                        new LegacyRightOfUsePreferenceFloorValueRangeRule(7.1, 4978.8),
                        new LegacyRightOfUsePreferenceAllowedNameRule(new ArrayList<>(List.of("legacy", "primary"))),
                        new LegacyRightOfUsePreferenceRequiredNameRule("legacy right of use preference needs this field"),
                        new LegacyRightOfUsePreferenceCodeLengthRule(32),
                        new LegacyRightOfUsePreferenceNameLengthRule(3600),
                        new LegacyRightOfUsePreferenceRequiredCodeRule("legacy right of use preference needs this field"))));
    }
}
