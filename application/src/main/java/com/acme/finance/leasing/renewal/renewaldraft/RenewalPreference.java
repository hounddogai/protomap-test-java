package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.text.Text;

/** One renewal preference, with what the planners need to act on it. */
public final class RenewalPreference {
    private final String code;
    private final String name;
    private final String reviewer;
    private final String region;
    private int updatedAt;
    private final String source;
    private final double principal;
    private final double maximum;
    private final String fiscalPeriod;
    private final String phone;
    private RenewalPreferenceStatus status;

    public RenewalPreference(
            String code,
            String name,
            String reviewer,
            String region,
            int updatedAt,
            String source,
            double principal,
            double maximum,
            String fiscalPeriod,
            String phone,
            RenewalPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.region = region;
        this.updatedAt = updatedAt;
        this.source = source;
        this.principal = principal;
        this.maximum = maximum;
        this.fiscalPeriod = fiscalPeriod;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getRegion() {
        return region;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSource() {
        return source;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getPhone() {
        return phone;
    }

    public RenewalPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalPreferenceStatus status) {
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

    public boolean canMoveTo(RenewalPreferenceStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RenewalPreferenceStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RenewalPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedTotal() {
        return Math.round((maximum + (double) updatedAt) * 100.0) / 100.0;
    }

    public RenewalPreference copy() {
        return new RenewalPreference(
                code,
                name,
                reviewer,
                region,
                updatedAt,
                source,
                principal,
                maximum,
                fiscalPeriod,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
