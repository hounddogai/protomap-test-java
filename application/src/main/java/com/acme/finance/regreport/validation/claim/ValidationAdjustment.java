package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.text.Text;

/** One validation adjustment, with what the planners need to act on it. */
public final class ValidationAdjustment {
    private String code;
    private final String label;
    private final String checksum;
    private String segment;
    private final String summary;
    private int version;
    private double interestRate;
    private ValidationAdjustmentStatus status;

    public ValidationAdjustment(
            String code,
            String label,
            String checksum,
            String segment,
            String summary,
            int version,
            double interestRate,
            ValidationAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.segment = segment;
        this.summary = summary;
        this.version = version;
        this.interestRate = interestRate;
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

    public String getChecksum() {
        return checksum;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getSummary() {
        return summary;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public ValidationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationAdjustmentStatus status) {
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

    public boolean canMoveTo(ValidationAdjustmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netVolume() {
        return Math.round((double) version * interestRate * 100.0) / 100.0;
    }

    public ValidationAdjustment copy() {
        return new ValidationAdjustment(code, label, checksum, segment, summary, version, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
