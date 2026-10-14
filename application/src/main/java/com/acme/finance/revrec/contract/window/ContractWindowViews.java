package com.acme.finance.revrec.contract.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractWindowViews {
    private ContractWindowViews() {}

    public static ContractWindowView toContractWindowView(ContractWindow item) {
        return new ContractWindowView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Text.truncate(item.getTitle(), 80),
                Text.truncate(item.getOwnerId(), 80),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getSource(), 80),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractWindowView> toContractWindowViews(List<ContractWindow> items) {
        List<ContractWindowView> views = new ArrayList<>();
        for (ContractWindow item : items) {
            views.add(toContractWindowView(item));
        }
        return views;
    }

    public static double sumContractWindowView(ContractWindowView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return (double) parsedPriority + parsedApprovalLimit + (double) parsedSequence;
    }
}
