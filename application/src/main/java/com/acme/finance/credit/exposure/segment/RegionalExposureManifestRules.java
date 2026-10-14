package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public final class RegionalExposureManifestRules {
    private RegionalExposureManifestRules() {}

    public static RegionalExposureManifestValidator defaultRegionalExposureManifestValidator() {
        return new RegionalExposureManifestValidator(
                new ArrayList<>(List.of(
                        new RegionalExposureManifestDiscountRangeRule(9.6, 1529.1),
                        new RegionalExposureManifestRequiredLabelRule("regional exposure manifest needs a value"),
                        new RegionalExposureManifestCodePrefixRule("OPS"),
                        new RegionalExposureManifestWindowDaysRangeRule(32, 86400),
                        new RegionalExposureManifestAllowedCodeRule(new ArrayList<>(List.of("tiered"))))));
    }
}
