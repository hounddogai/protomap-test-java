package com.acme.finance.revrec.standaloneprice.estimate;

public final class StandalonePriceTemplates {
    private StandalonePriceTemplates() {}

    /** Starts a standalone price template in status planned. */
    public static StandalonePriceTemplate newStandalonePriceTemplate(String code, String label) {
        return new StandalonePriceTemplate(
                code,
                label,
                0.0,
                0,
                0.0,
                0,
                0,
                0.0,
                0.0,
                StandalonePriceTemplateStatus.PLANNED);
    }
}
