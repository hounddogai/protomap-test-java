package com.acme.finance.regreport.attestation.window;

import com.acme.finance.kit.text.Text;

/** A attestation window. Its code is unique within a tenant. */
public final class AttestationWindow {
    private final String code;
    private final String title;
    private final String locale;
    private final double fxRate;
    private final double exposure;
    private final double rate;
    private AttestationWindowStatus status;

    public AttestationWindow(
            String code,
            String title,
            String locale,
            double fxRate,
            double exposure,
            double rate,
            AttestationWindowStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.fxRate = fxRate;
        this.exposure = exposure;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLocale() {
        return locale;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getExposure() {
        return exposure;
    }

    public double getRate() {
        return rate;
    }

    public AttestationWindowStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationWindowStatus status) {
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

    public boolean canMoveTo(AttestationWindowStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == AttestationWindowStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AttestationWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "attestation window", code);
    }

    public double adjustedValue() {
        return Math.round((rate - fxRate) * 100.0) / 100.0;
    }

    public AttestationWindow copy() {
        return new AttestationWindow(code, title, locale, fxRate, exposure, rate, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
