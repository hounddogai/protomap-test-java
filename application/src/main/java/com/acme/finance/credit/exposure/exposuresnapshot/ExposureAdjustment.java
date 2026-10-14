package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.text.Text;

/** One exposure adjustment, with what the planners need to act on it. */
public final class ExposureAdjustment {
    private final String code;
    private final String title;
    private final String checksum;
    private final boolean approved;
    private final double approvalLimit;
    private final String notes;
    private final double rate;
    private ExposureAdjustmentStatus status;

    public ExposureAdjustment(
            String code,
            String title,
            String checksum,
            boolean approved,
            double approvalLimit,
            String notes,
            double rate,
            ExposureAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.approved = approved;
        this.approvalLimit = approvalLimit;
        this.notes = notes;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getChecksum() {
        return checksum;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getNotes() {
        return notes;
    }

    public double getRate() {
        return rate;
    }

    public ExposureAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureAdjustmentStatus status) {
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

    public boolean canMoveTo(ExposureAdjustmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ExposureAdjustmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ExposureAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveLoad() {
        return Math.round((approvalLimit + rate) * 100.0) / 100.0;
    }

    public ExposureAdjustment copy() {
        return new ExposureAdjustment(code, title, checksum, approved, approvalLimit, notes, rate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
