package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.text.Text;

/** A distribution preference. Its code is unique within a tenant. */
public final class DistributionPreference {
    private final String code;
    private final String label;
    private final int windowDays;
    private final double rate;
    private final double interestRate;
    private final String title;
    private final boolean archived;
    private final String phone;
    private int version;
    private final double ratio;
    private DistributionPreferenceStatus status;

    public DistributionPreference(
            String code,
            String label,
            int windowDays,
            double rate,
            double interestRate,
            String title,
            boolean archived,
            String phone,
            int version,
            double ratio,
            DistributionPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.rate = rate;
        this.interestRate = interestRate;
        this.title = title;
        this.archived = archived;
        this.phone = phone;
        this.version = version;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getRate() {
        return rate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getPhone() {
        return phone;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getRatio() {
        return ratio;
    }

    public DistributionPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DistributionPreferenceStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == DistributionPreferenceStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(DistributionPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "distribution preference", code);
    }

    public double weightedValue() {
        return Math.round((interestRate + (double) version) * 100.0) / 100.0;
    }

    public DistributionPreference copy() {
        return new DistributionPreference(
                code,
                label,
                windowDays,
                rate,
                interestRate,
                title,
                archived,
                phone,
                version,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
