package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalCommitmentAssignmentViews {
    private RegionalCommitmentAssignmentViews() {}

    public static RegionalCommitmentAssignmentView toRegionalCommitmentAssignmentView(RegionalCommitmentAssignment item) {
        return new RegionalCommitmentAssignmentView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getCounterparty(), 64),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getSummary(),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalCommitmentAssignmentView> toRegionalCommitmentAssignmentViews(List<RegionalCommitmentAssignment> items) {
        List<RegionalCommitmentAssignmentView> views = new ArrayList<>();
        for (RegionalCommitmentAssignment item : items) {
            views.add(toRegionalCommitmentAssignmentView(item));
        }
        return views;
    }

    public static double sumRegionalCommitmentAssignmentView(RegionalCommitmentAssignmentView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedRevision + parsedInterestRate + (double) parsedCreatedAt;
    }
}
