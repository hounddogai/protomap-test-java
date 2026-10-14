package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.text.Text;

/** One filing quota, with what the planners need to act on it. */
public final class FilingQuota {
    private final String code;
    private final String name;
    private int version;
    private final double threshold;
    private final boolean active;
    private final int windowDays;
    private FilingQuotaStatus status;

    public FilingQuota(
            String code,
            String name,
            int version,
            double threshold,
            boolean active,
            int windowDays,
            FilingQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.threshold = threshold;
        this.active = active;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getThreshold() {
        return threshold;
    }

    public boolean isActive() {
        return active;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public FilingQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(FilingQuotaStatus status) {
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

    public boolean canMoveTo(FilingQuotaStatus next) {
        switch (status) {
            case NEW -> {
                return next == FilingQuotaStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == FilingQuotaStatus.DONE || next == FilingQuotaStatus.FAILED;
            }
            case DONE -> {
                return next == FilingQuotaStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FilingQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round(((double) windowDays + (double) version) * 100.0) / 100.0;
    }

    public FilingQuota copy() {
        return new FilingQuota(code, name, version, threshold, active, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
