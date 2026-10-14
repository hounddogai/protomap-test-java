package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.text.Text;

/** One default filing manifest, with what the planners need to act on it. */
public final class DefaultFilingManifest {
    private final String code;
    private final String name;
    private final String checksum;
    private int expiresAt;
    private final double rate;
    private final String unit;
    private final int windowDays;
    private DefaultFilingManifestStatus status;

    public DefaultFilingManifest(
            String code,
            String name,
            String checksum,
            int expiresAt,
            double rate,
            String unit,
            int windowDays,
            DefaultFilingManifestStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.expiresAt = expiresAt;
        this.rate = rate;
        this.unit = unit;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getRate() {
        return rate;
    }

    public String getUnit() {
        return unit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public DefaultFilingManifestStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultFilingManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultFilingManifestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == DefaultFilingManifestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(DefaultFilingManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default filing manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedExposure() {
        return Math.round(((double) expiresAt + (double) windowDays) * 100.0) / 100.0;
    }

    public DefaultFilingManifest copy() {
        return new DefaultFilingManifest(code, name, checksum, expiresAt, rate, unit, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
