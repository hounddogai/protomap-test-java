package com.acme.finance.taxops.provision.digest;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionSnapshotRules {
    private ProvisionSnapshotRules() {}

    public static ProvisionSnapshotValidator defaultProvisionSnapshotValidator() {
        return new ProvisionSnapshotValidator(
                new ArrayList<>(List.of(
                        new ProvisionSnapshotExpiresAtRangeRule(16, 16),
                        new ProvisionSnapshotRequiredCurrencyRule("provision snapshot needs an entry"),
                        new ProvisionSnapshotLimitRangeRule(64, 255))));
    }
}
