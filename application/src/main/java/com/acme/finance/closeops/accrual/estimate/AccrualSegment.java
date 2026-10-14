package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.text.Text;

/** One accrual segment, with what the planners need to act on it. */
public final class AccrualSegment {
    private final String code;
    private String name;
    private String counterparty;
    private int version;
    private final int windowDays;
    private final int attempts;
    private double minimum;
    private String checksum;
    private final String entityCode;
    private final String externalRef;
    private AccrualSegmentStatus status;

    public AccrualSegment(
            String code,
            String name,
            String counterparty,
            int version,
            int windowDays,
            int attempts,
            double minimum,
            String checksum,
            String entityCode,
            String externalRef,
            AccrualSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.version = version;
        this.windowDays = windowDays;
        this.attempts = attempts;
        this.minimum = minimum;
        this.checksum = checksum;
        this.entityCode = entityCode;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public AccrualSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AccrualSegmentStatus.VALIDATED || next == AccrualSegmentStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AccrualSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedExposure() {
        return Math.round(minimum * (double) windowDays * 100.0) / 100.0;
    }

    public AccrualSegment copy() {
        return new AccrualSegment(
                code,
                name,
                counterparty,
                version,
                windowDays,
                attempts,
                minimum,
                checksum,
                entityCode,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
