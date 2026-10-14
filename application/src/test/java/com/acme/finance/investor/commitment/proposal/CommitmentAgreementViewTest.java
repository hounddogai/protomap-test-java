package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentAgreement item = CommitmentAgreements.newCommitmentAgreement("code-277", "label-200");
        CommitmentAgreementView view = CommitmentAgreementViews.toCommitmentAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentAgreementViews.toCommitmentAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
