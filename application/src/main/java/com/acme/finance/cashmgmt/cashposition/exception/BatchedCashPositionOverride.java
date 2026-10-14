package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.text.Text;

/** One batched cash position override, with what the planners need to act on it. */
public final class BatchedCashPositionOverride {
    private String code;
    private final String label;
    private String counterparty;
    private String segment;
    private final double approvalLimit;
    private final double exposure;
    private final String notes;
    private final String timezone;
    private int version;
    private final String unit;
    private final double amount;
    private BatchedCashPositionOverrideStatus status;

    public BatchedCashPositionOverride(
            String code,
            String label,
            String counterparty,
            String segment,
            double approvalLimit,
            double exposure,
            String notes,
            String timezone,
            int version,
            String unit,
            double amount,
            BatchedCashPositionOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.counterparty = counterparty;
        this.segment = segment;
        this.approvalLimit = approvalLimit;
        this.exposure = exposure;
        this.notes = notes;
        this.timezone = timezone;
        this.version = version;
        this.unit = unit;
        this.amount = amount;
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

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getExposure() {
        return exposure;
    }

    public String getNotes() {
        return notes;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getUnit() {
        return unit;
    }

    public double getAmount() {
        return amount;
    }

    public BatchedCashPositionOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCashPositionOverrideStatus status) {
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

    public boolean canMoveTo(BatchedCashPositionOverrideStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == BatchedCashPositionOverrideStatus.DRAINING;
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

    public void moveTo(BatchedCashPositionOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched cash position override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched cash position override", code);
    }

    public double weightedLoad() {
        return Math.round(exposure * approvalLimit * 100.0) / 100.0;
    }

    public BatchedCashPositionOverride copy() {
        return new BatchedCashPositionOverride(
                code,
                label,
                counterparty,
                segment,
                approvalLimit,
                exposure,
                notes,
                timezone,
                version,
                unit,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
