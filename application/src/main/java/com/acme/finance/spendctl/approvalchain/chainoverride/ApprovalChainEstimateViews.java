package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainEstimateViews {
    private ApprovalChainEstimateViews() {}

    public static ApprovalChainEstimateView toApprovalChainEstimateView(ApprovalChainEstimate item) {
        return new ApprovalChainEstimateView(
                item.getCode(),
                item.getTitle(),
                item.getCategory(),
                item.getEntityCode(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getName(), 64),
                item.getSource(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainEstimateView> toApprovalChainEstimateViews(List<ApprovalChainEstimate> items) {
        List<ApprovalChainEstimateView> views = new ArrayList<>();
        for (ApprovalChainEstimate item : items) {
            views.add(toApprovalChainEstimateView(item));
        }
        return views;
    }

    public static double sumApprovalChainEstimateView(ApprovalChainEstimateView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedLimit + parsedTaxRate + (double) parsedValueDate;
    }
}
