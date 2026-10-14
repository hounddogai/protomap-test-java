package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualDeferralClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualDeferralClaim item = ManualDeferralClaims.newManualDeferralClaim("code-412", "name-396");
        ManualDeferralClaimView view = ManualDeferralClaimViews.toManualDeferralClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualDeferralClaimViews.toManualDeferralClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
