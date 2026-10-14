package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.text.Text;

/** A validation cycle. Its code is unique within a tenant. */
public final class ValidationCycle {
    private String code;
    private final String name;
    private String timezone;
    private double floorValue;
    private final double approvalLimit;
    private String checksum;
    private final int limit;
    private final int retries;
    private final String segment;
    private final String summary;
    private final double rate;
    private ValidationCycleStatus status;

    public ValidationCycle(
            String code,
            String name,
            String timezone,
            double floorValue,
            double approvalLimit,
            String checksum,
            int limit,
            int retries,
            String segment,
            String summary,
            double rate,
            ValidationCycleStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.floorValue = floorValue;
        this.approvalLimit = approvalLimit;
        this.checksum = checksum;
        this.limit = limit;
        this.retries = retries;
        this.segment = segment;
        this.summary = summary;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getLimit() {
        return limit;
    }

    public int getRetries() {
        return retries;
    }

    public String getSegment() {
        return segment;
    }

    public String getSummary() {
        return summary;
    }

    public double getRate() {
        return rate;
    }

    public ValidationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationCycleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ValidationCycleStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == ValidationCycleStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == ValidationCycleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ValidationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedVolume() {
        return Math.round((floorValue - approvalLimit) * 100.0) / 100.0;
    }

    public ValidationCycle copy() {
        return new ValidationCycle(
                code,
                name,
                timezone,
                floorValue,
                approvalLimit,
                checksum,
                limit,
                retries,
                segment,
                summary,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
