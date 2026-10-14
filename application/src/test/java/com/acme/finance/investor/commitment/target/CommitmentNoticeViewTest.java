package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentNotice item = CommitmentNotices.newCommitmentNotice("code-540", "label-950");
        CommitmentNoticeView view = CommitmentNoticeViews.toCommitmentNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentNoticeViews.toCommitmentNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
