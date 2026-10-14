package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingTemplatePolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingTemplatePolicy item = RollingTemplatePolicies.newRollingTemplatePolicy("code-434", "label-915");
        RollingTemplatePolicyView view = RollingTemplatePolicyViews.toRollingTemplatePolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingTemplatePolicyViews.toRollingTemplatePolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
