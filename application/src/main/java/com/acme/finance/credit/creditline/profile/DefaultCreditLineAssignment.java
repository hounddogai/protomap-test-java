package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.text.Text;

/** A default credit line assignment. Its code is unique within a tenant. */
public final class DefaultCreditLineAssignment {
    private final String code;
    private String label;
    private int windowDays;
    private String checksum;
    private String region;
    private int endsAt;
    private int batchSize;
    private DefaultCreditLineAssignmentStatus status;

    public DefaultCreditLineAssignment(
            String code,
            String label,
            int windowDays,
            String checksum,
            String region,
            int endsAt,
            int batchSize,
            DefaultCreditLineAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.checksum = checksum;
        this.region = region;
        this.endsAt = endsAt;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public DefaultCreditLineAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultCreditLineAssignmentStatus status) {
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

    public boolean canMoveTo(DefaultCreditLineAssignmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == DefaultCreditLineAssignmentStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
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
                return next == DefaultCreditLineAssignmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(DefaultCreditLineAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default credit line assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedValue() {
        return Math.round((double) windowDays * (double) endsAt * 100.0) / 100.0;
    }

    public DefaultCreditLineAssignment copy() {
        return new DefaultCreditLineAssignment(code, label, windowDays, checksum, region, endsAt, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
