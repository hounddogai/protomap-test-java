package com.acme.finance.leasing.renewal.proposal;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A batched renewal proposal. Its code is unique within a tenant. */
public final class BatchedRenewalProposal {
    private final String code;
    private final String title;
    private final String counterparty;
    private final List<String> tags;
    private final double taxRate;
    private final double amount;
    private final String checksum;
    private final String name;
    private final String label;
    private final String fiscalPeriod;
    private final double minimum;
    private BatchedRenewalProposalStatus status;

    public BatchedRenewalProposal(
            String code,
            String title,
            String counterparty,
            List<String> tags,
            double taxRate,
            double amount,
            String checksum,
            String name,
            String label,
            String fiscalPeriod,
            double minimum,
            BatchedRenewalProposalStatus status) {
        this.code = code;
        this.title = title;
        this.counterparty = counterparty;
        this.tags = tags;
        this.taxRate = taxRate;
        this.amount = amount;
        this.checksum = checksum;
        this.name = name;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getAmount() {
        return amount;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getName() {
        return name;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getMinimum() {
        return minimum;
    }

    public BatchedRenewalProposalStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedRenewalProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedRenewalProposalStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BatchedRenewalProposalStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == BatchedRenewalProposalStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedRenewalProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched renewal proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched renewal proposal", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netVolume() {
        return Math.round((minimum - taxRate) * 100.0) / 100.0;
    }

    public BatchedRenewalProposal copy() {
        return new BatchedRenewalProposal(
                code,
                title,
                counterparty,
                tags,
                taxRate,
                amount,
                checksum,
                name,
                label,
                fiscalPeriod,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
