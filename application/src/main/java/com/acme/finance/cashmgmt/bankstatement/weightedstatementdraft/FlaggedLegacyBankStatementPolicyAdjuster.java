package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyBankStatementPolicyAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyBankStatementPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyBankStatementPolicy item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
