package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingDigest item = WithholdingDigests.newWithholdingDigest("code-882", "title-632");
        WithholdingDigestView view = WithholdingDigestViews.toWithholdingDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingDigestViews.toWithholdingDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
