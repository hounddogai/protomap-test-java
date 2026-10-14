package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentAgreementViews {
    private CommitmentAgreementViews() {}

    public static CommitmentAgreementView toCommitmentAgreementView(CommitmentAgreement item) {
        return new CommitmentAgreementView(
                item.getCode(),
                item.getLabel(),
                item.getContactEmail(),
                item.getGlAccount(),
                Text.truncate(item.getTimezone(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getCategory(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentAgreementView> toCommitmentAgreementViews(List<CommitmentAgreement> items) {
        List<CommitmentAgreementView> views = new ArrayList<>();
        for (CommitmentAgreement item : items) {
            views.add(toCommitmentAgreementView(item));
        }
        return views;
    }

    public static double sumCommitmentAgreementView(CommitmentAgreementView view) {
        double parsedCost = Double.parseDouble(view.costText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedCost + (double) parsedValueDate;
    }
}
