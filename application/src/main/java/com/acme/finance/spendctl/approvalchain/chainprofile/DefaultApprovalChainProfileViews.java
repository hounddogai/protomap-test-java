package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultApprovalChainProfileViews {
    private DefaultApprovalChainProfileViews() {}

    public static DefaultApprovalChainProfileView toDefaultApprovalChainProfileView(DefaultApprovalChainProfile item) {
        return new DefaultApprovalChainProfileView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                item.getCountry(),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getGraceDays()),
                item.getLedgerCode(),
                Text.truncate(item.getInvoiceRef(), 64),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultApprovalChainProfileView> toDefaultApprovalChainProfileViews(List<DefaultApprovalChainProfile> items) {
        List<DefaultApprovalChainProfileView> views = new ArrayList<>();
        for (DefaultApprovalChainProfile item : items) {
            views.add(toDefaultApprovalChainProfileView(item));
        }
        return views;
    }

    public static double sumDefaultApprovalChainProfileView(DefaultApprovalChainProfileView view) {
        double parsedCost = Double.parseDouble(view.costText());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return parsedCost + (double) parsedGraceDays + (double) parsedExpiresAt;
    }
}
