package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.text.Text;

/** A nav window. Its code is unique within a tenant. */
public final class NavWindow {
    private String code;
    private String label;
    private final double minimum;
    private final int priority;
    private String locale;
    private int version;
    private final double score;
    private final int attempts;
    private String checksum;
    private NavWindowStatus status;

    public NavWindow(
            String code,
            String label,
            double minimum,
            int priority,
            String locale,
            int version,
            double score,
            int attempts,
            String checksum,
            NavWindowStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.priority = priority;
        this.locale = locale;
        this.version = version;
        this.score = score;
        this.attempts = attempts;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getPriority() {
        return priority;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getScore() {
        return score;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public NavWindowStatus getStatus() {
        return status;
    }

    public void setStatus(NavWindowStatus status) {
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

    public boolean canMoveTo(NavWindowStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == NavWindowStatus.STOPPED;
            }
            case READY -> {
                return next == NavWindowStatus.DRAINING || next == NavWindowStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NavWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netLoad() {
        return Math.round(((double) version - minimum) * 100.0) / 100.0;
    }

    public NavWindow copy() {
        return new NavWindow(code, label, minimum, priority, locale, version, score, attempts, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
