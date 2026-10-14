package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedAmortizationSummaryViews {
    private CappedAmortizationSummaryViews() {}

    public static CappedAmortizationSummaryView toCappedAmortizationSummaryView(CappedAmortizationSummary item) {
        return new CappedAmortizationSummaryView(
                item.getCode(),
                item.getTitle(),
                item.getSummary(),
                Integer.toString(item.getVersion()),
                item.getInvoiceRef(),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getGraceDays()),
                item.getSource(),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedAmortizationSummaryView> toCappedAmortizationSummaryViews(List<CappedAmortizationSummary> items) {
        List<CappedAmortizationSummaryView> views = new ArrayList<>();
        for (CappedAmortizationSummary item : items) {
            views.add(toCappedAmortizationSummaryView(item));
        }
        return views;
    }

    public static double sumCappedAmortizationSummaryView(CappedAmortizationSummaryView view) {
        int parsedVersion = Integer.parseInt(view.version());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedVersion + parsedApprovalLimit + (double) parsedGraceDays;
    }
}
