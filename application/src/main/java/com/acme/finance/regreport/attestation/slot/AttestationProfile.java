package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.text.Text;

/** One attestation profile, with what the planners need to act on it. */
public final class AttestationProfile {
    private String code;
    private String title;
    private final int durationMinutes;
    private final String label;
    private double ceiling;
    private final double fxRate;
    private final boolean pinned;
    private final int attempts;
    private AttestationProfileStatus status;

    public AttestationProfile(
            String code,
            String title,
            int durationMinutes,
            String label,
            double ceiling,
            double fxRate,
            boolean pinned,
            int attempts,
            AttestationProfileStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.label = label;
        this.ceiling = ceiling;
        this.fxRate = fxRate;
        this.pinned = pinned;
        this.attempts = attempts;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getLabel() {
        return label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getFxRate() {
        return fxRate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getAttempts() {
        return attempts;
    }

    public AttestationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationProfileStatus status) {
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

    public boolean canMoveTo(AttestationProfileStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AttestationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveTotal() {
        return Math.round((ceiling + (double) attempts) * 100.0) / 100.0;
    }

    public AttestationProfile copy() {
        return new AttestationProfile(code, title, durationMinutes, label, ceiling, fxRate, pinned, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
