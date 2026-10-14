package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled exposure snapshot and its current status. */
public final class ScheduledExposureSnapshot {
    private String code;
    private final String title;
    private int updatedAt;
    private String ownerId;
    private int revision;
    private final double threshold;
    private double interestRate;
    private String fiscalPeriod;
    private ScheduledExposureSnapshotStatus status;

    public ScheduledExposureSnapshot(
            String code,
            String title,
            int updatedAt,
            String ownerId,
            int revision,
            double threshold,
            double interestRate,
            String fiscalPeriod,
            ScheduledExposureSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.ownerId = ownerId;
        this.revision = revision;
        this.threshold = threshold;
        this.interestRate = interestRate;
        this.fiscalPeriod = fiscalPeriod;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public ScheduledExposureSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledExposureSnapshotStatus status) {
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

    public boolean canMoveTo(ScheduledExposureSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ScheduledExposureSnapshotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledExposureSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled exposure snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveVolume() {
        return Math.round((double) updatedAt * (double) revision * 100.0) / 100.0;
    }

    public ScheduledExposureSnapshot copy() {
        return new ScheduledExposureSnapshot(
                code,
                title,
                updatedAt,
                ownerId,
                revision,
                threshold,
                interestRate,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
