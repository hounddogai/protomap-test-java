package com.acme.finance.cashmgmt.cashposition.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionPreferenceViews {
    private CashPositionPreferenceViews() {}

    public static CashPositionPreferenceView toCashPositionPreferenceView(CashPositionPreference item) {
        return new CashPositionPreferenceView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Text.truncate(item.getUnit(), 64),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getCostCenter(), 64),
                Text.truncate(item.getCategory(), 80),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionPreferenceView> toCashPositionPreferenceViews(List<CashPositionPreference> items) {
        List<CashPositionPreferenceView> views = new ArrayList<>();
        for (CashPositionPreference item : items) {
            views.add(toCashPositionPreferenceView(item));
        }
        return views;
    }

    public static double sumCashPositionPreferenceView(CashPositionPreferenceView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedTenorDays + parsedApprovalLimit + parsedThreshold;
    }
}
