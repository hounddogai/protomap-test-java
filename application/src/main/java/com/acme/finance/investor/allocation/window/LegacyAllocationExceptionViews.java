package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAllocationExceptionViews {
    private LegacyAllocationExceptionViews() {}

    public static LegacyAllocationExceptionView toLegacyAllocationExceptionView(LegacyAllocationException item) {
        return new LegacyAllocationExceptionView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyAllocationExceptionView> toLegacyAllocationExceptionViews(List<LegacyAllocationException> items) {
        List<LegacyAllocationExceptionView> views = new ArrayList<>();
        for (LegacyAllocationException item : items) {
            views.add(toLegacyAllocationExceptionView(item));
        }
        return views;
    }

    public static double sumLegacyAllocationExceptionView(LegacyAllocationExceptionView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        double parsedRate = Double.parseDouble(view.rateText());
        return (double) parsedLimit + parsedApprovalLimit + parsedRate;
    }
}
