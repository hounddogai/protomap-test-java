package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.text.Text;

/** One collateral estimate, with what the planners need to act on it. */
public final class CollateralEstimate {
    private final String code;
    private final String name;
    private final boolean approved;
    private final String timezone;
    private final double amount;
    private final String currency;
    private final double maximum;
    private final boolean archived;
    private final int sequence;
    private CollateralEstimateStatus status;

    public CollateralEstimate(
            String code,
            String name,
            boolean approved,
            String timezone,
            double amount,
            String currency,
            double maximum,
            boolean archived,
            int sequence,
            CollateralEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.timezone = timezone;
        this.amount = amount;
        this.currency = currency;
        this.maximum = maximum;
        this.archived = archived;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getSequence() {
        return sequence;
    }

    public CollateralEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CollateralEstimateStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == CollateralEstimateStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == CollateralEstimateStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CollateralEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netVolume() {
        return Math.round((maximum - amount) * 100.0) / 100.0;
    }

    public CollateralEstimate copy() {
        return new CollateralEstimate(
                code,
                name,
                approved,
                timezone,
                amount,
                currency,
                maximum,
                archived,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
