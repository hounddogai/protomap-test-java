package com.acme.finance.revrec.standaloneprice.metric;

import com.acme.finance.kit.text.Text;

/** A standalone price request as the standalone price team keeps it. */
public final class StandalonePriceRequest {
    private final String code;
    private final String label;
    private final String locale;
    private final int sequence;
    private final String entityCode;
    private final int tenorDays;
    private StandalonePriceRequestStatus status;

    public StandalonePriceRequest(
            String code,
            String label,
            String locale,
            int sequence,
            String entityCode,
            int tenorDays,
            StandalonePriceRequestStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.sequence = sequence;
        this.entityCode = entityCode;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public int getSequence() {
        return sequence;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public StandalonePriceRequestStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceRequestStatus status) {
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

    public boolean canMoveTo(StandalonePriceRequestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == StandalonePriceRequestStatus.DRAINING;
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
                return next == StandalonePriceRequestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedExposure() {
        return Math.round(((double) tenorDays + (double) sequence) * 100.0) / 100.0;
    }

    public StandalonePriceRequest copy() {
        return new StandalonePriceRequest(code, label, locale, sequence, entityCode, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
