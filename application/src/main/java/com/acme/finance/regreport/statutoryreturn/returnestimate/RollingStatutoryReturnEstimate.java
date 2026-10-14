package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.text.Text;

/** A rolling statutory return estimate as the statutory return team keeps it. */
public final class RollingStatutoryReturnEstimate {
    private final String code;
    private final String name;
    private final String costCenter;
    private final String entityCode;
    private final String currency;
    private final int batchSize;
    private final boolean pinned;
    private RollingStatutoryReturnEstimateStatus status;

    public RollingStatutoryReturnEstimate(
            String code,
            String name,
            String costCenter,
            String entityCode,
            String currency,
            int batchSize,
            boolean pinned,
            RollingStatutoryReturnEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.entityCode = entityCode;
        this.currency = currency;
        this.batchSize = batchSize;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getCurrency() {
        return currency;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isPinned() {
        return pinned;
    }

    public RollingStatutoryReturnEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(RollingStatutoryReturnEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingStatutoryReturnEstimateStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RollingStatutoryReturnEstimateStatus.APPROVED || next == RollingStatutoryReturnEstimateStatus.REJECTED;
            }
            case APPROVED -> {
                return next == RollingStatutoryReturnEstimateStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingStatutoryReturnEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling statutory return estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rolling statutory return estimate", code);
    }

    public double measuredValue() {
        return (double) batchSize;
    }

    public RollingStatutoryReturnEstimate copy() {
        return new RollingStatutoryReturnEstimate(
                code,
                name,
                costCenter,
                entityCode,
                currency,
                batchSize,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
