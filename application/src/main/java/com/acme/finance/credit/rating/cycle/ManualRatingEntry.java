package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.text.Text;

/** A manual rating entry. Its code is unique within a tenant. */
public final class ManualRatingEntry {
    private final String code;
    private final String name;
    private final String counterparty;
    private final double approvalLimit;
    private final int batchSize;
    private final String currency;
    private final double weight;
    private final double discount;
    private final String fiscalPeriod;
    private final double budget;
    private ManualRatingEntryStatus status;

    public ManualRatingEntry(
            String code,
            String name,
            String counterparty,
            double approvalLimit,
            int batchSize,
            String currency,
            double weight,
            double discount,
            String fiscalPeriod,
            double budget,
            ManualRatingEntryStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.approvalLimit = approvalLimit;
        this.batchSize = batchSize;
        this.currency = currency;
        this.weight = weight;
        this.discount = discount;
        this.fiscalPeriod = fiscalPeriod;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCurrency() {
        return currency;
    }

    public double getWeight() {
        return weight;
    }

    public double getDiscount() {
        return discount;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getBudget() {
        return budget;
    }

    public ManualRatingEntryStatus getStatus() {
        return status;
    }

    public void setStatus(ManualRatingEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualRatingEntryStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ManualRatingEntryStatus.SCHEDULED || next == ManualRatingEntryStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ManualRatingEntryStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == ManualRatingEntryStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ManualRatingEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual rating entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual rating entry", code);
    }

    public double netTotal() {
        return Math.round(approvalLimit * (double) batchSize * 100.0) / 100.0;
    }

    public ManualRatingEntry copy() {
        return new ManualRatingEntry(
                code,
                name,
                counterparty,
                approvalLimit,
                batchSize,
                currency,
                weight,
                discount,
                fiscalPeriod,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
