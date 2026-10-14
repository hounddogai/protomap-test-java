package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractRequestViews {
    private ContractRequestViews() {}

    public static ContractRequestView toContractRequestView(ContractRequest item) {
        return new ContractRequestView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isActive()),
                item.getOwnerId(),
                item.getSegment(),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getReviewer(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractRequestView> toContractRequestViews(List<ContractRequest> items) {
        List<ContractRequestView> views = new ArrayList<>();
        for (ContractRequest item : items) {
            views.add(toContractRequestView(item));
        }
        return views;
    }

    public static double sumContractRequestView(ContractRequestView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return (double) parsedEndsAt + parsedRatio;
    }
}
