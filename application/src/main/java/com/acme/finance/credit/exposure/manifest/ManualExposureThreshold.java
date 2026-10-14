package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a manual exposure threshold and its current status. */
public final class ManualExposureThreshold {
    private final String code;
    private final String name;
    private final boolean archived;
    private final double minimum;
    private final String locale;
    private ManualExposureThresholdStatus status;

    public ManualExposureThreshold(
            String code,
            String name,
            boolean archived,
            double minimum,
            String locale,
            ManualExposureThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.minimum = minimum;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getLocale() {
        return locale;
    }

    public ManualExposureThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ManualExposureThresholdStatus status) {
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

    public boolean canMoveTo(ManualExposureThresholdStatus next) {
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
                switch (next) {
                    case STOPPED -> {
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
                return next == ManualExposureThresholdStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ManualExposureThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual exposure threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return minimum;
    }

    public ManualExposureThreshold copy() {
        return new ManualExposureThreshold(code, name, archived, minimum, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
