package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.List;

public final class LenientStandalonePriceManifestRules {
    private LenientStandalonePriceManifestRules() {}

    public static LenientStandalonePriceManifestValidator defaultLenientStandalonePriceManifestValidator() {
        return new LenientStandalonePriceManifestValidator(
                new ArrayList<>(List.of(
                        new LenientStandalonePriceManifestRequiredCategoryRule(
                                "lenient standalone price manifest needs a value"),
                        new LenientStandalonePriceManifestRegionLengthRule(86400),
                        new LenientStandalonePriceManifestRequiredLabelRule("lenient standalone price manifest needs a value"),
                        new LenientStandalonePriceManifestApprovalLimitRangeRule(8.0, 1336.9))));
    }
}
