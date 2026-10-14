package com.acme.finance.taxops.taxlot.entry;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotEntryRules {
    private TaxLotEntryRules() {}

    public static TaxLotEntryValidator defaultTaxLotEntryValidator() {
        return new TaxLotEntryValidator(
                new ArrayList<>(List.of(
                        new TaxLotEntryCodePrefixRule("X"),
                        new TaxLotEntryRequiredExternalRefRule("tax lot entry needs an entry"),
                        new TaxLotEntryNameLengthRule(255))));
    }
}
