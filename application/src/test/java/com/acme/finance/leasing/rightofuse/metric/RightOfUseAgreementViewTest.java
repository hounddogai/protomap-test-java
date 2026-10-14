package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseAgreement item = RightOfUseAgreements.newRightOfUseAgreement("code-997", "label-586");
        RightOfUseAgreementView view = RightOfUseAgreementViews.toRightOfUseAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseAgreementViews.toRightOfUseAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
