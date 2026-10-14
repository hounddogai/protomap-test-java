package com.acme.finance.regreport.attestation.group;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive attestation group and its current status. */
public final class AdaptiveAttestationGroup {
    private final String code;
    private final String name;
    private int updatedAt;
    private final int bookingDate;
    private int version;
    private final double approvalLimit;
    private final boolean archived;
    private final int durationMinutes;
    private final int graceDays;
    private AdaptiveAttestationGroupStatus status;

    public AdaptiveAttestationGroup(
            String code,
            String name,
            int updatedAt,
            int bookingDate,
            int version,
            double approvalLimit,
            boolean archived,
            int durationMinutes,
            int graceDays,
            AdaptiveAttestationGroupStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.bookingDate = bookingDate;
        this.version = version;
        this.approvalLimit = approvalLimit;
        this.archived = archived;
        this.durationMinutes = durationMinutes;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public AdaptiveAttestationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveAttestationGroupStatus status) {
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

    public boolean canMoveTo(AdaptiveAttestationGroupStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AdaptiveAttestationGroupStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == AdaptiveAttestationGroupStatus.RESOLVED || next == AdaptiveAttestationGroupStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == AdaptiveAttestationGroupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveAttestationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive attestation group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netValue() {
        return Math.round(((double) durationMinutes + (double) updatedAt) * 100.0) / 100.0;
    }

    public AdaptiveAttestationGroup copy() {
        return new AdaptiveAttestationGroup(
                code,
                name,
                updatedAt,
                bookingDate,
                version,
                approvalLimit,
                archived,
                durationMinutes,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
