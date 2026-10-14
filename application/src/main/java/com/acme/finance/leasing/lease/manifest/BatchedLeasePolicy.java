package com.acme.finance.leasing.lease.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a batched lease policy and its current status. */
public final class BatchedLeasePolicy {
    private String code;
    private final String label;
    private int endsAt;
    private final int valueDate;
    private String description;
    private final int graceDays;
    private String timezone;
    private BatchedLeasePolicyStatus status;

    public BatchedLeasePolicy(
            String code,
            String label,
            int endsAt,
            int valueDate,
            String description,
            int graceDays,
            String timezone,
            BatchedLeasePolicyStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.valueDate = valueDate;
        this.description = description;
        this.graceDays = graceDays;
        this.timezone = timezone;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public BatchedLeasePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedLeasePolicyStatus status) {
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

    public boolean canMoveTo(BatchedLeasePolicyStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == BatchedLeasePolicyStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BatchedLeasePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched lease policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "batched lease policy", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) valueDate + (double) graceDays) * 100.0) / 100.0;
    }

    public BatchedLeasePolicy copy() {
        return new BatchedLeasePolicy(code, label, endsAt, valueDate, description, graceDays, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
