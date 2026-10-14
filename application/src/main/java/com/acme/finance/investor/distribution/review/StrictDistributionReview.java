package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.text.Text;

/** A strict distribution review as the distribution team keeps it. */
public final class StrictDistributionReview {
    private String code;
    private String label;
    private int version;
    private final int valueDate;
    private String checksum;
    private final String contactEmail;
    private StrictDistributionReviewStatus status;

    public StrictDistributionReview(
            String code,
            String label,
            int version,
            int valueDate,
            String checksum,
            String contactEmail,
            StrictDistributionReviewStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.valueDate = valueDate;
        this.checksum = checksum;
        this.contactEmail = contactEmail;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public StrictDistributionReviewStatus getStatus() {
        return status;
    }

    public void setStatus(StrictDistributionReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictDistributionReviewStatus next) {
        switch (status) {
            case NEW -> {
                return next == StrictDistributionReviewStatus.DONE || next == StrictDistributionReviewStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == StrictDistributionReviewStatus.FAILED;
            }
            case DONE -> {
                return next == StrictDistributionReviewStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(StrictDistributionReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict distribution review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round((double) valueDate * (double) version * 100.0) / 100.0;
    }

    public StrictDistributionReview copy() {
        return new StrictDistributionReview(code, label, version, valueDate, checksum, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
