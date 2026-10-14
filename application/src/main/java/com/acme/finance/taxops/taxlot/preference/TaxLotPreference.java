package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One tax lot preference, with what the planners need to act on it. */
public final class TaxLotPreference {
    private final String code;
    private final String title;
    private final List<String> tags;
    private double interestRate;
    private int createdAt;
    private String externalRef;
    private final String timezone;
    private final int durationMinutes;
    private final double fxRate;
    private TaxLotPreferenceStatus status;

    public TaxLotPreference(
            String code,
            String title,
            List<String> tags,
            double interestRate,
            int createdAt,
            String externalRef,
            String timezone,
            int durationMinutes,
            double fxRate,
            TaxLotPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.interestRate = interestRate;
        this.createdAt = createdAt;
        this.externalRef = externalRef;
        this.timezone = timezone;
        this.durationMinutes = durationMinutes;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getFxRate() {
        return fxRate;
    }

    public TaxLotPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotPreferenceStatus status) {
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

    public boolean canMoveTo(TaxLotPreferenceStatus next) {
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
                switch (next) {
                    case READY -> {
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
                return next == TaxLotPreferenceStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tax lot preference", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveVolume() {
        return Math.round(interestRate * (double) createdAt * 100.0) / 100.0;
    }

    public TaxLotPreference copy() {
        return new TaxLotPreference(
                code,
                title,
                tags,
                interestRate,
                createdAt,
                externalRef,
                timezone,
                durationMinutes,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
