package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.text.Text;

/** A strict distribution override as the distribution team keeps it. */
public final class StrictDistributionOverride {
    private final String code;
    private final String label;
    private final String contactEmail;
    private final int quantity;
    private final double score;
    private StrictDistributionOverrideStatus status;

    public StrictDistributionOverride(
            String code,
            String label,
            String contactEmail,
            int quantity,
            double score,
            StrictDistributionOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.quantity = quantity;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getScore() {
        return score;
    }

    public StrictDistributionOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(StrictDistributionOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictDistributionOverrideStatus next) {
        switch (status) {
            case IDLE -> {
                return next == StrictDistributionOverrideStatus.WARMING;
            }
            case WARMING -> {
                return next == StrictDistributionOverrideStatus.READY;
            }
            case READY -> {
                return next == StrictDistributionOverrideStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictDistributionOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict distribution override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedValue() {
        return Math.round((score - (double) quantity) * 100.0) / 100.0;
    }

    public StrictDistributionOverride copy() {
        return new StrictDistributionOverride(code, label, contactEmail, quantity, score, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
