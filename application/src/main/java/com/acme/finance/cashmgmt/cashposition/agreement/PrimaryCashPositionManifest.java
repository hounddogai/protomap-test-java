package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.text.Text;

/** A primary cash position manifest as the cash position team keeps it. */
public final class PrimaryCashPositionManifest {
    private String code;
    private String name;
    private int attempts;
    private final int sequence;
    private double exposure;
    private double maximum;
    private PrimaryCashPositionManifestStatus status;

    public PrimaryCashPositionManifest(
            String code,
            String name,
            int attempts,
            int sequence,
            double exposure,
            double maximum,
            PrimaryCashPositionManifestStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.sequence = sequence;
        this.exposure = exposure;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getSequence() {
        return sequence;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public PrimaryCashPositionManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryCashPositionManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryCashPositionManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == PrimaryCashPositionManifestStatus.SUSPENDED || next == PrimaryCashPositionManifestStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == PrimaryCashPositionManifestStatus.SUSPENDED || next == PrimaryCashPositionManifestStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == PrimaryCashPositionManifestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryCashPositionManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary cash position manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedVolume() {
        return Math.round((maximum - (double) attempts) * 100.0) / 100.0;
    }

    public PrimaryCashPositionManifest copy() {
        return new PrimaryCashPositionManifest(code, name, attempts, sequence, exposure, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
