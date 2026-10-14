package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a spend limit snapshot and its current status. */
public final class SpendLimitSnapshot {
    private final String code;
    private final String label;
    private final String fiscalPeriod;
    private final double ceiling;
    private final String costCenter;
    private final int attempts;
    private final String glAccount;
    private final double exposure;
    private final String segment;
    private final String timezone;
    private int revision;
    private SpendLimitSnapshotStatus status;

    public SpendLimitSnapshot(
            String code,
            String label,
            String fiscalPeriod,
            double ceiling,
            String costCenter,
            int attempts,
            String glAccount,
            double exposure,
            String segment,
            String timezone,
            int revision,
            SpendLimitSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.ceiling = ceiling;
        this.costCenter = costCenter;
        this.attempts = attempts;
        this.glAccount = glAccount;
        this.exposure = exposure;
        this.segment = segment;
        this.timezone = timezone;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getExposure() {
        return exposure;
    }

    public String getSegment() {
        return segment;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public SpendLimitSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SpendLimitSnapshotStatus.REJECTED;
            }
            case APPROVED -> {
                return next == SpendLimitSnapshotStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "spend limit snapshot", code);
    }

    public double projectedTotal() {
        return Math.round(((double) attempts - exposure) * 100.0) / 100.0;
    }

    public SpendLimitSnapshot copy() {
        return new SpendLimitSnapshot(
                code,
                label,
                fiscalPeriod,
                ceiling,
                costCenter,
                attempts,
                glAccount,
                exposure,
                segment,
                timezone,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
