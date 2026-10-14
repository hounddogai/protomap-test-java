package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedCommitmentMappingViews {
    private CappedCommitmentMappingViews() {}

    public static CappedCommitmentMappingView toCappedCommitmentMappingView(CappedCommitmentMapping item) {
        return new CappedCommitmentMappingView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getRevision()),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedCommitmentMappingView> toCappedCommitmentMappingViews(List<CappedCommitmentMapping> items) {
        List<CappedCommitmentMappingView> views = new ArrayList<>();
        for (CappedCommitmentMapping item : items) {
            views.add(toCappedCommitmentMappingView(item));
        }
        return views;
    }

    public static double sumCappedCommitmentMappingView(CappedCommitmentMappingView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedRevision + parsedInterestRate + parsedFloorValue;
    }
}
