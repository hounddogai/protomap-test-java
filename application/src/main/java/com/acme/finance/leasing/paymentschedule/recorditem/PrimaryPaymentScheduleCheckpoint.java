package com.acme.finance.leasing.paymentschedule.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One primary payment schedule checkpoint, with what the planners need to act on it. */
public final class PrimaryPaymentScheduleCheckpoint {
    private final String code;
    private final String name;
    private final int quantity;
    private final String segment;
    private int startsAt;
    private final int retries;
    private final Map<String, String> attributes;
    private int version;
    private final double maximum;
    private final int priority;
    private final int batchSize;
    private PrimaryPaymentScheduleCheckpointStatus status;

    public PrimaryPaymentScheduleCheckpoint(
            String code,
            String name,
            int quantity,
            String segment,
            int startsAt,
            int retries,
            Map<String, String> attributes,
            int version,
            double maximum,
            int priority,
            int batchSize,
            PrimaryPaymentScheduleCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.segment = segment;
        this.startsAt = startsAt;
        this.retries = retries;
        this.attributes = attributes;
        this.version = version;
        this.maximum = maximum;
        this.priority = priority;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSegment() {
        return segment;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getRetries() {
        return retries;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getPriority() {
        return priority;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public PrimaryPaymentScheduleCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryPaymentScheduleCheckpointStatus status) {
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

    public boolean canMoveTo(PrimaryPaymentScheduleCheckpointStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PrimaryPaymentScheduleCheckpointStatus.READY || next == PrimaryPaymentScheduleCheckpointStatus.STOPPED;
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
                return next == PrimaryPaymentScheduleCheckpointStatus.DRAINING;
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

    public void moveTo(PrimaryPaymentScheduleCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary payment schedule checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "primary payment schedule checkpoint", code);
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

    public double weightedValue() {
        return Math.round(maximum * (double) batchSize * 100.0) / 100.0;
    }

    public PrimaryPaymentScheduleCheckpoint copy() {
        return new PrimaryPaymentScheduleCheckpoint(
                code,
                name,
                quantity,
                segment,
                startsAt,
                retries,
                attributes,
                version,
                maximum,
                priority,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
