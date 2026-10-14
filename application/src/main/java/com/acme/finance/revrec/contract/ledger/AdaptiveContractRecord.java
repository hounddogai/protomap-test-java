package com.acme.finance.revrec.contract.ledger;

import com.acme.finance.kit.text.Text;

/** A adaptive contract record. Its code is unique within a tenant. */
public final class AdaptiveContractRecord {
    private final String code;
    private final String name;
    private final int attempts;
    private final double threshold;
    private double discount;
    private double weight;
    private final boolean pinned;
    private AdaptiveContractRecordStatus status;

    public AdaptiveContractRecord(
            String code,
            String name,
            int attempts,
            double threshold,
            double discount,
            double weight,
            boolean pinned,
            AdaptiveContractRecordStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.threshold = threshold;
        this.discount = discount;
        this.weight = weight;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public boolean isPinned() {
        return pinned;
    }

    public AdaptiveContractRecordStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveContractRecordStatus status) {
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

    public boolean canMoveTo(AdaptiveContractRecordStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AdaptiveContractRecordStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == AdaptiveContractRecordStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == AdaptiveContractRecordStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveContractRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive contract record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedExposure() {
        return Math.round((threshold + weight) * 100.0) / 100.0;
    }

    public AdaptiveContractRecord copy() {
        return new AdaptiveContractRecord(code, name, attempts, threshold, discount, weight, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
