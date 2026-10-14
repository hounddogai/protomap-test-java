package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled exposure bundle and its current status. */
public final class ScheduledExposureBundle {
    private final String code;
    private final String name;
    private final double ratio;
    private final double exposure;
    private final double principal;
    private int revision;
    private ScheduledExposureBundleStatus status;

    public ScheduledExposureBundle(
            String code,
            String name,
            double ratio,
            double exposure,
            double principal,
            int revision,
            ScheduledExposureBundleStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.exposure = exposure;
        this.principal = principal;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRatio() {
        return ratio;
    }

    public double getExposure() {
        return exposure;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public ScheduledExposureBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledExposureBundleStatus status) {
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

    public boolean canMoveTo(ScheduledExposureBundleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ScheduledExposureBundleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ScheduledExposureBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled exposure bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round((exposure + (double) revision) * 100.0) / 100.0;
    }

    public ScheduledExposureBundle copy() {
        return new ScheduledExposureBundle(code, name, ratio, exposure, principal, revision, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
