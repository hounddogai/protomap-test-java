package com.acme.finance.investor.commitment.quota;

import com.acme.finance.kit.text.Text;

/** One weighted commitment profile, with what the planners need to act on it. */
public final class WeightedCommitmentProfile {
    private final String code;
    private final String name;
    private final String invoiceRef;
    private final double amount;
    private final String timezone;
    private final String costCenter;
    private final int capacity;
    private final String currency;
    private final String glAccount;
    private final String reviewer;
    private WeightedCommitmentProfileStatus status;

    public WeightedCommitmentProfile(
            String code,
            String name,
            String invoiceRef,
            double amount,
            String timezone,
            String costCenter,
            int capacity,
            String currency,
            String glAccount,
            String reviewer,
            WeightedCommitmentProfileStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.amount = amount;
        this.timezone = timezone;
        this.costCenter = costCenter;
        this.capacity = capacity;
        this.currency = currency;
        this.glAccount = glAccount;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getAmount() {
        return amount;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCurrency() {
        return currency;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getReviewer() {
        return reviewer;
    }

    public WeightedCommitmentProfileStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedCommitmentProfileStatus status) {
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

    public boolean canMoveTo(WeightedCommitmentProfileStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == WeightedCommitmentProfileStatus.IN_PROGRESS || next == WeightedCommitmentProfileStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == WeightedCommitmentProfileStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == WeightedCommitmentProfileStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedCommitmentProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted commitment profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedLoad() {
        return Math.round((double) capacity * amount * 100.0) / 100.0;
    }

    public WeightedCommitmentProfile copy() {
        return new WeightedCommitmentProfile(
                code,
                name,
                invoiceRef,
                amount,
                timezone,
                costCenter,
                capacity,
                currency,
                glAccount,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
