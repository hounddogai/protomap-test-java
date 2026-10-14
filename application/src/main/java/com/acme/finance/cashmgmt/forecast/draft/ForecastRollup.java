package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.text.Text;

/** A forecast rollup as the forecast team keeps it. */
public final class ForecastRollup {
    private String code;
    private final String label;
    private String currency;
    private final String name;
    private final String ownerId;
    private final String externalRef;
    private final String checksum;
    private final double discount;
    private final double approvalLimit;
    private final boolean active;
    private ForecastRollupStatus status;

    public ForecastRollup(
            String code,
            String label,
            String currency,
            String name,
            String ownerId,
            String externalRef,
            String checksum,
            double discount,
            double approvalLimit,
            boolean active,
            ForecastRollupStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.name = name;
        this.ownerId = ownerId;
        this.externalRef = externalRef;
        this.checksum = checksum;
        this.discount = discount;
        this.approvalLimit = approvalLimit;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getDiscount() {
        return discount;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isActive() {
        return active;
    }

    public ForecastRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastRollupStatus status) {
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

    public boolean canMoveTo(ForecastRollupStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ForecastRollupStatus.PENDING || next == ForecastRollupStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ForecastRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedValue() {
        return Math.round((approvalLimit + discount) * 100.0) / 100.0;
    }

    public ForecastRollup copy() {
        return new ForecastRollup(
                code,
                label,
                currency,
                name,
                ownerId,
                externalRef,
                checksum,
                discount,
                approvalLimit,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
