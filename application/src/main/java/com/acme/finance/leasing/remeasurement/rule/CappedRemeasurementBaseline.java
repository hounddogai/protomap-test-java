package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A capped remeasurement baseline. Its code is unique within a tenant. */
public final class CappedRemeasurementBaseline {
    private final String code;
    private final String name;
    private int expiresAt;
    private final int durationMinutes;
    private final double threshold;
    private final Map<String, String> attributes;
    private String channel;
    private final int bookingDate;
    private final double approvalLimit;
    private final String invoiceRef;
    private CappedRemeasurementBaselineStatus status;

    public CappedRemeasurementBaseline(
            String code,
            String name,
            int expiresAt,
            int durationMinutes,
            double threshold,
            Map<String, String> attributes,
            String channel,
            int bookingDate,
            double approvalLimit,
            String invoiceRef,
            CappedRemeasurementBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.durationMinutes = durationMinutes;
        this.threshold = threshold;
        this.attributes = attributes;
        this.channel = channel;
        this.bookingDate = bookingDate;
        this.approvalLimit = approvalLimit;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getThreshold() {
        return threshold;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public CappedRemeasurementBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(CappedRemeasurementBaselineStatus status) {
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

    public boolean canMoveTo(CappedRemeasurementBaselineStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CappedRemeasurementBaselineStatus.ACTIVE;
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
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == CappedRemeasurementBaselineStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CappedRemeasurementBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped remeasurement baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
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

    public double adjustedVolume() {
        return Math.round(approvalLimit * (double) bookingDate * 100.0) / 100.0;
    }

    public CappedRemeasurementBaseline copy() {
        return new CappedRemeasurementBaseline(
                code,
                name,
                expiresAt,
                durationMinutes,
                threshold,
                attributes,
                channel,
                bookingDate,
                approvalLimit,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
