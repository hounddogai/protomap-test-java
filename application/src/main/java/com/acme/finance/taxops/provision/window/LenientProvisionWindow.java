package com.acme.finance.taxops.provision.window;

import com.acme.finance.kit.text.Text;

/** One lenient provision window, with what the planners need to act on it. */
public final class LenientProvisionWindow {
    private final String code;
    private final String name;
    private final int batchSize;
    private final boolean archived;
    private final double threshold;
    private final String glAccount;
    private final String entityCode;
    private final String reviewer;
    private final String unit;
    private final double discount;
    private final double maximum;
    private LenientProvisionWindowStatus status;

    public LenientProvisionWindow(
            String code,
            String name,
            int batchSize,
            boolean archived,
            double threshold,
            String glAccount,
            String entityCode,
            String reviewer,
            String unit,
            double discount,
            double maximum,
            LenientProvisionWindowStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.archived = archived;
        this.threshold = threshold;
        this.glAccount = glAccount;
        this.entityCode = entityCode;
        this.reviewer = reviewer;
        this.unit = unit;
        this.discount = discount;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getUnit() {
        return unit;
    }

    public double getDiscount() {
        return discount;
    }

    public double getMaximum() {
        return maximum;
    }

    public LenientProvisionWindowStatus getStatus() {
        return status;
    }

    public void setStatus(LenientProvisionWindowStatus status) {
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

    public boolean canMoveTo(LenientProvisionWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LenientProvisionWindowStatus.ACTIVE;
            }
            case PENDING -> {
                return next == LenientProvisionWindowStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == LenientProvisionWindowStatus.SUSPENDED || next == LenientProvisionWindowStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == LenientProvisionWindowStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LenientProvisionWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient provision window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedExposure() {
        return Math.round((maximum + discount) * 100.0) / 100.0;
    }

    public LenientProvisionWindow copy() {
        return new LenientProvisionWindow(
                code,
                name,
                batchSize,
                archived,
                threshold,
                glAccount,
                entityCode,
                reviewer,
                unit,
                discount,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
