package com.acme.finance.leasing.rightofuse.usetier;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryRightOfUseTierRules {
    private PrimaryRightOfUseTierRules() {}

    public static PrimaryRightOfUseTierValidator defaultPrimaryRightOfUseTierValidator() {
        return new PrimaryRightOfUseTierValidator(
                new ArrayList<>(List.of(
                        new PrimaryRightOfUseTierLocaleLengthRule(64),
                        new PrimaryRightOfUseTierVisibleGuardRule(8.3),
                        new PrimaryRightOfUseTierAllowedCodeRule(new ArrayList<>(List.of("manual"))))));
    }
}
