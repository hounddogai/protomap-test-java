package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingValidationPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingValidationPolicy item = RollingValidationPolicies.newRollingValidationPolicy("code-314", "label-897");
        RollingValidationPolicyView view = RollingValidationPolicyViews.toRollingValidationPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingValidationPolicyViews.toRollingValidationPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
