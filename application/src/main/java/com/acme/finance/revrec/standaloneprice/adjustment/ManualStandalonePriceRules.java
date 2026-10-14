package com.acme.finance.revrec.standaloneprice.adjustment;

public final class ManualStandalonePriceRules {
    private ManualStandalonePriceRules() {}

    /** Starts a manual standalone price rule in status planned. */
    public static ManualStandalonePriceRule newManualStandalonePriceRule(String code, String title) {
        return new ManualStandalonePriceRule(code, title, "", "", 0, ManualStandalonePriceRuleStatus.PLANNED);
    }
}
