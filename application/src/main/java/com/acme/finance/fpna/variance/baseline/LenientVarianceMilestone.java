package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.text.Text;

/** One lenient variance milestone, with what the planners need to act on it. */
public final class LenientVarianceMilestone {
    private String code;
    private final String label;
    private final double ratio;
    private final int durationMinutes;
    private final int batchSize;
    private final int bookingDate;
    private final int capacity;
    private final String contactEmail;
    private final int attempts;
    private String checksum;
    private LenientVarianceMilestoneStatus status;

    public LenientVarianceMilestone(
            String code,
            String label,
            double ratio,
            int durationMinutes,
            int batchSize,
            int bookingDate,
            int capacity,
            String contactEmail,
            int attempts,
            String checksum,
            LenientVarianceMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.durationMinutes = durationMinutes;
        this.batchSize = batchSize;
        this.bookingDate = bookingDate;
        this.capacity = capacity;
        this.contactEmail = contactEmail;
        this.attempts = attempts;
        this.checksum = checksum;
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

    public double getRatio() {
        return ratio;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public LenientVarianceMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(LenientVarianceMilestoneStatus status) {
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

    public boolean canMoveTo(LenientVarianceMilestoneStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LenientVarianceMilestoneStatus.GRANTED || next == LenientVarianceMilestoneStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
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

    public void moveTo(LenientVarianceMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient variance milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lenient variance milestone", code);
    }

    public double projectedValue() {
        return Math.round((double) attempts * (double) durationMinutes * 100.0) / 100.0;
    }

    public LenientVarianceMilestone copy() {
        return new LenientVarianceMilestone(
                code,
                label,
                ratio,
                durationMinutes,
                batchSize,
                bookingDate,
                capacity,
                contactEmail,
                attempts,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
