package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementPreferenceViews {
    private BankStatementPreferenceViews() {}

    public static BankStatementPreferenceView toBankStatementPreferenceView(BankStatementPreference item) {
        return new BankStatementPreferenceView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getEntityCode(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getPhone(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementPreferenceView> toBankStatementPreferenceViews(List<BankStatementPreference> items) {
        List<BankStatementPreferenceView> views = new ArrayList<>();
        for (BankStatementPreference item : items) {
            views.add(toBankStatementPreferenceView(item));
        }
        return views;
    }

    public static double sumBankStatementPreferenceView(BankStatementPreferenceView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedApprovalLimit + (double) parsedCapacity + parsedRate;
    }
}
