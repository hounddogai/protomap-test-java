package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentScoreViews {
    private CommitmentScoreViews() {}

    public static CommitmentScoreView toCommitmentScoreView(CommitmentScore item) {
        return new CommitmentScoreView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getCostCenter(),
                item.getContactEmail(),
                Integer.toString(item.getValueDate()),
                item.getInvoiceRef(),
                item.getLedgerCode(),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentScoreView> toCommitmentScoreViews(List<CommitmentScore> items) {
        List<CommitmentScoreView> views = new ArrayList<>();
        for (CommitmentScore item : items) {
            views.add(toCommitmentScoreView(item));
        }
        return views;
    }

    public static double sumCommitmentScoreView(CommitmentScoreView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedValueDate;
    }
}
