package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnAgreement item = StatutoryReturnAgreements.newStatutoryReturnAgreement("code-601", "title-697");
        StatutoryReturnAgreementView view = StatutoryReturnAgreementViews.toStatutoryReturnAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnAgreementViews.toStatutoryReturnAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
