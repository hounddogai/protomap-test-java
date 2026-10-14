package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a remeasurement checkpoint and its current status. */
public final class RemeasurementCheckpoint {
    private String code;
    private final String title;
    private final int bookingDate;
    private final Map<String, String> attributes;
    private final int sequence;
    private String checksum;
    private final int attempts;
    private final String externalRef;
    private RemeasurementCheckpointStatus status;

    public RemeasurementCheckpoint(
            String code,
            String title,
            int bookingDate,
            Map<String, String> attributes,
            int sequence,
            String checksum,
            int attempts,
            String externalRef,
            RemeasurementCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.attributes = attributes;
        this.sequence = sequence;
        this.checksum = checksum;
        this.attempts = attempts;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getSequence() {
        return sequence;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public RemeasurementCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementCheckpointStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RemeasurementCheckpointStatus.GRANTED || next == RemeasurementCheckpointStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == RemeasurementCheckpointStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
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

    public double adjustedExposure() {
        return Math.round(((double) bookingDate + (double) sequence) * 100.0) / 100.0;
    }

    public RemeasurementCheckpoint copy() {
        return new RemeasurementCheckpoint(
                code,
                title,
                bookingDate,
                attributes,
                sequence,
                checksum,
                attempts,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
