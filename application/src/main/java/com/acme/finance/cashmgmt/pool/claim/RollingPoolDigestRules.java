package com.acme.finance.cashmgmt.pool.claim;

import java.util.ArrayList;
import java.util.List;

public final class RollingPoolDigestRules {
    private RollingPoolDigestRules() {}

    public static RollingPoolDigestValidator defaultRollingPoolDigestValidator() {
        return new RollingPoolDigestValidator(
                new ArrayList<>(List.of(
                        new RollingPoolDigestCodeLengthRule(64),
                        new RollingPoolDigestRequiredLabelRule("rolling pool digest needs a value"),
                        new RollingPoolDigestCodePrefixRule("Q"))));
    }
}
