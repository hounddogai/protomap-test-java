package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.text.Text;

/** One pending provision checkpoint, with what the planners need to act on it. */
public final class PendingProvisionCheckpoint {
    private final String code;
    private final String title;
    private int limit;
    private final double discount;
    private final int quantity;
    private String description;
    private final String fiscalPeriod;
    private PendingProvisionCheckpointStatus status;

    public PendingProvisionCheckpoint(
            String code,
            String title,
            int limit,
            double discount,
            int quantity,
            String description,
            String fiscalPeriod,
            PendingProvisionCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.discount = discount;
        this.quantity = quantity;
        this.description = description;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getDiscount() {
        return discount;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public PendingProvisionCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PendingProvisionCheckpointStatus status) {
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

    public boolean canMoveTo(PendingProvisionCheckpointStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == PendingProvisionCheckpointStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PendingProvisionCheckpointStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PendingProvisionCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending provision checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending provision checkpoint", code);
    }

    public double effectiveVolume() {
        return Math.round((double) quantity * discount * 100.0) / 100.0;
    }

    public PendingProvisionCheckpoint copy() {
        return new PendingProvisionCheckpoint(
                code,
                title,
                limit,
                discount,
                quantity,
                description,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
