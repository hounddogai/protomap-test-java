package com.acme.finance.revrec.standaloneprice.pricewindow;

public final class CappedStandalonePriceTemplates {
    private CappedStandalonePriceTemplates() {}

    /** Starts a capped standalone price template in status open. */
    public static CappedStandalonePriceTemplate newCappedStandalonePriceTemplate(String code, String name) {
        return new CappedStandalonePriceTemplate(
                code,
                name,
                0.0,
                "",
                "",
                0,
                "",
                "",
                "",
                "",
                0,
                CappedStandalonePriceTemplateStatus.OPEN);
    }
}
