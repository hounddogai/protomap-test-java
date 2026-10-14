package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationLedgerViews {
    private AmortizationLedgerViews() {}

    public static AmortizationLedgerView toAmortizationLedgerView(AmortizationLedger item) {
        return new AmortizationLedgerView(
                item.getCode(),
                item.getLabel(),
                item.getCostCenter(),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getCurrency(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationLedgerView> toAmortizationLedgerViews(List<AmortizationLedger> items) {
        List<AmortizationLedgerView> views = new ArrayList<>();
        for (AmortizationLedger item : items) {
            views.add(toAmortizationLedgerView(item));
        }
        return views;
    }

    public static double sumAmortizationLedgerView(AmortizationLedgerView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        return (double) parsedPriority;
    }
}
