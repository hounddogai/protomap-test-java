package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryBillingDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryBillingDigest item = PrimaryBillingDigests.newPrimaryBillingDigest("code-368", "title-611");
        PrimaryBillingDigestView view = PrimaryBillingDigestViews.toPrimaryBillingDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryBillingDigestViews.toPrimaryBillingDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
