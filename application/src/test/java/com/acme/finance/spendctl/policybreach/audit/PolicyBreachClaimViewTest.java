package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachClaim item = PolicyBreachClaims.newPolicyBreachClaim("code-793", "title-781");
        PolicyBreachClaimView view = PolicyBreachClaimViews.toPolicyBreachClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachClaimViews.toPolicyBreachClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
