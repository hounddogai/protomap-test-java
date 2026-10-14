package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public final class CappedStandalonePriceTemplateRules {
    private CappedStandalonePriceTemplateRules() {}

    public static CappedStandalonePriceTemplateValidator defaultCappedStandalonePriceTemplateValidator() {
        return new CappedStandalonePriceTemplateValidator(
                new ArrayList<>(List.of(
                        new CappedStandalonePriceTemplateNameLengthRule(80),
                        new CappedStandalonePriceTemplateBookingDateRangeRule(16, 255),
                        new CappedStandalonePriceTemplateStartsAtRangeRule(32, 32),
                        new CappedStandalonePriceTemplateLedgerCodeLengthRule(80),
                        new CappedStandalonePriceTemplateExternalRefLengthRule(80))));
    }
}
