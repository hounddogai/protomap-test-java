package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.text.Text;

/** The record of a pending credit line quota and its current status. */
public final class PendingCreditLineQuota {
    private final String code;
    private final String name;
    private final String region;
    private final double maximum;
    private final boolean approved;
    private int revision;
    private final boolean archived;
    private final double ceiling;
    private final String timezone;
    private PendingCreditLineQuotaStatus status;

    public PendingCreditLineQuota(
            String code,
            String name,
            String region,
            double maximum,
            boolean approved,
            int revision,
            boolean archived,
            double ceiling,
            String timezone,
            PendingCreditLineQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.maximum = maximum;
        this.approved = approved;
        this.revision = revision;
        this.archived = archived;
        this.ceiling = ceiling;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getTimezone() {
        return timezone;
    }

    public PendingCreditLineQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCreditLineQuotaStatus status) {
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

    public boolean canMoveTo(PendingCreditLineQuotaStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PendingCreditLineQuotaStatus.REVOKED;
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

    public void moveTo(PendingCreditLineQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending credit line quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedExposure() {
        return Math.round((maximum - ceiling) * 100.0) / 100.0;
    }

    public PendingCreditLineQuota copy() {
        return new PendingCreditLineQuota(
                code,
                name,
                region,
                maximum,
                approved,
                revision,
                archived,
                ceiling,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
