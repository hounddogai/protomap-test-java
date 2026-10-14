package com.acme.finance.regreport.template.manifest;

import java.util.ArrayList;
import java.util.List;

public final class RegionalTemplateTierRules {
    private RegionalTemplateTierRules() {}

    public static RegionalTemplateTierValidator defaultRegionalTemplateTierValidator() {
        return new RegionalTemplateTierValidator(
                new ArrayList<>(List.of(
                        new RegionalTemplateTierEntityCodeLengthRule(1000),
                        new RegionalTemplateTierExposureRangeRule(3.3, 2835.2),
                        new RegionalTemplateTierApprovalLimitRangeRule(8.0, 2811.3),
                        new RegionalTemplateTierActiveGuardRule(5.7),
                        new RegionalTemplateTierNameLengthRule(3600))));
    }
}
