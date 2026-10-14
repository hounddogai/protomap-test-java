package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A manual sweep batch as the sweep team keeps it. */
public final class ManualSweepBatch {
    private final String code;
    private final String name;
    private final int bookingDate;
    private final Map<String, String> attributes;
    private final double approvalLimit;
    private ManualSweepBatchStatus status;

    public ManualSweepBatch(
            String code,
            String name,
            int bookingDate,
            Map<String, String> attributes,
            double approvalLimit,
            ManualSweepBatchStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.attributes = attributes;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public ManualSweepBatchStatus getStatus() {
        return status;
    }

    public void setStatus(ManualSweepBatchStatus status) {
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

    public boolean canMoveTo(ManualSweepBatchStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ManualSweepBatchStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == ManualSweepBatchStatus.SUSPENDED || next == ManualSweepBatchStatus.CLOSED;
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

    public void moveTo(ManualSweepBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual sweep batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual sweep batch", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedValue() {
        return Math.round((double) bookingDate * approvalLimit * 100.0) / 100.0;
    }

    public ManualSweepBatch copy() {
        return new ManualSweepBatch(code, name, bookingDate, attributes, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
