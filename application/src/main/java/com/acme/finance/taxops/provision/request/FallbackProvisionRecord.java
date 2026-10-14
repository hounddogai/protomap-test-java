package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.text.Text;

/** A fallback provision record as the provision team keeps it. */
public final class FallbackProvisionRecord {
    private final String code;
    private final String label;
    private final double amount;
    private final int quantity;
    private final String source;
    private final int limit;
    private final String region;
    private final boolean active;
    private final boolean approved;
    private final String entityCode;
    private FallbackProvisionRecordStatus status;

    public FallbackProvisionRecord(
            String code,
            String label,
            double amount,
            int quantity,
            String source,
            int limit,
            String region,
            boolean active,
            boolean approved,
            String entityCode,
            FallbackProvisionRecordStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.quantity = quantity;
        this.source = source;
        this.limit = limit;
        this.region = region;
        this.active = active;
        this.approved = approved;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getAmount() {
        return amount;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSource() {
        return source;
    }

    public int getLimit() {
        return limit;
    }

    public String getRegion() {
        return region;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public FallbackProvisionRecordStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackProvisionRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackProvisionRecordStatus next) {
        switch (status) {
            case NEW -> {
                return next == FallbackProvisionRecordStatus.RUNNING || next == FallbackProvisionRecordStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == FallbackProvisionRecordStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FallbackProvisionRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback provision record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round(((double) quantity + (double) limit) * 100.0) / 100.0;
    }

    public FallbackProvisionRecord copy() {
        return new FallbackProvisionRecord(
                code,
                label,
                amount,
                quantity,
                source,
                limit,
                region,
                active,
                approved,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
