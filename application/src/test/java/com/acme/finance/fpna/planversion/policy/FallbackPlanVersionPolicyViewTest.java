package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackPlanVersionPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackPlanVersionPolicy item = FallbackPlanVersionPolicies.newFallbackPlanVersionPolicy("code-353", "label-337");
        FallbackPlanVersionPolicyView view = FallbackPlanVersionPolicyViews.toFallbackPlanVersionPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackPlanVersionPolicyViews.toFallbackPlanVersionPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
