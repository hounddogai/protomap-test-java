package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAmortizationRecordViews {
    private LegacyAmortizationRecordViews() {}

    public static LegacyAmortizationRecordView toLegacyAmortizationRecordView(LegacyAmortizationRecord item) {
        return new LegacyAmortizationRecordView(
                item.getCode(),
                item.getTitle(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getDescription(),
                String.valueOf(item.isVisible()),
                item.getGlAccount(),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyAmortizationRecordView> toLegacyAmortizationRecordViews(List<LegacyAmortizationRecord> items) {
        List<LegacyAmortizationRecordView> views = new ArrayList<>();
        for (LegacyAmortizationRecord item : items) {
            views.add(toLegacyAmortizationRecordView(item));
        }
        return views;
    }

    public static double sumLegacyAmortizationRecordView(LegacyAmortizationRecordView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedScore = Double.parseDouble(view.score());
        return parsedApprovalLimit + parsedExposure + parsedScore;
    }
}
