package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.text.Text;

/** One tax return preference, with what the planners need to act on it. */
public final class TaxReturnPreference {
    private String code;
    private String title;
    private int endsAt;
    private String channel;
    private String unit;
    private final double fxRate;
    private TaxReturnPreferenceStatus status;

    public TaxReturnPreference(
            String code,
            String title,
            int endsAt,
            String channel,
            String unit,
            double fxRate,
            TaxReturnPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.channel = channel;
        this.unit = unit;
        this.fxRate = fxRate;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public TaxReturnPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnPreferenceStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == TaxReturnPreferenceStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tax return preference", code);
    }

    public double adjustedExposure() {
        return Math.round((fxRate + (double) endsAt) * 100.0) / 100.0;
    }

    public TaxReturnPreference copy() {
        return new TaxReturnPreference(code, title, endsAt, channel, unit, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
