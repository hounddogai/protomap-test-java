package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanTemplate item = HeadcountPlanTemplates.newHeadcountPlanTemplate("code-238", "name-589");
        HeadcountPlanTemplateView view = HeadcountPlanTemplateViews.toHeadcountPlanTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanTemplateViews.toHeadcountPlanTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
