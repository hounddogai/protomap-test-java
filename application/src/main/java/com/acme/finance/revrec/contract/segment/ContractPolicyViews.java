package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractPolicyViews {
    private ContractPolicyViews() {}

    public static ContractPolicyView toContractPolicyView(ContractPolicy item) {
        return new ContractPolicyView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getSource(),
                item.getCurrency(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getSummary(), 40),
                Text.truncate(item.getLocale(), 80),
                item.getCounterparty(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractPolicyView> toContractPolicyViews(List<ContractPolicy> items) {
        List<ContractPolicyView> views = new ArrayList<>();
        for (ContractPolicy item : items) {
            views.add(toContractPolicyView(item));
        }
        return views;
    }

    public static double sumContractPolicyView(ContractPolicyView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedRatio + (double) parsedGraceDays;
    }
}
