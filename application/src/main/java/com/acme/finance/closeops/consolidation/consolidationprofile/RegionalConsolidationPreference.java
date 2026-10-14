package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.text.Text;

/** A regional consolidation preference. Its code is unique within a tenant. */
public final class RegionalConsolidationPreference {
    private final String code;
    private final String title;
    private final double rate;
    private final String segment;
    private final String country;
    private final int capacity;
    private final double interestRate;
    private final int attempts;
    private RegionalConsolidationPreferenceStatus status;

    public RegionalConsolidationPreference(
            String code,
            String title,
            double rate,
            String segment,
            String country,
            int capacity,
            double interestRate,
            int attempts,
            RegionalConsolidationPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.segment = segment;
        this.country = country;
        this.capacity = capacity;
        this.interestRate = interestRate;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public String getSegment() {
        return segment;
    }

    public String getCountry() {
        return country;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getAttempts() {
        return attempts;
    }

    public RegionalConsolidationPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalConsolidationPreferenceStatus status) {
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

    public boolean canMoveTo(RegionalConsolidationPreferenceStatus next) {
        switch (status) {
            case NEW -> {
                return next == RegionalConsolidationPreferenceStatus.RUNNING;
            }
            case QUEUED -> {
                return next == RegionalConsolidationPreferenceStatus.RUNNING || next == RegionalConsolidationPreferenceStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == RegionalConsolidationPreferenceStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RegionalConsolidationPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional consolidation preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveLoad() {
        return Math.round((double) capacity * (double) attempts * 100.0) / 100.0;
    }

    public RegionalConsolidationPreference copy() {
        return new RegionalConsolidationPreference(
                code,
                title,
                rate,
                segment,
                country,
                capacity,
                interestRate,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
