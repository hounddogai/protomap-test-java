package com.acme.finance.credit.limitbreach.breachgroup;

public final class TieredLimitBreachGroups {
    private TieredLimitBreachGroups() {}

    /** Starts a tiered limit breach group in status idle. */
    public static TieredLimitBreachGroup newTieredLimitBreachGroup(String code, String label) {
        return new TieredLimitBreachGroup(code, label, "", "", 0.0, 0, "", TieredLimitBreachGroupStatus.IDLE);
    }
}
